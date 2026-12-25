package com.trekr.backend;

import com.sun.net.httpserver.HttpServer;
import com.trekr.backend.config.AssistantProperties;
import com.trekr.backend.dto.assistant.ChatMessage;
import com.trekr.backend.dto.assistant.ToolSpec;
import com.trekr.backend.exception.AssistantInvalidResponseException;
import com.trekr.backend.exception.AssistantProviderException;
import com.trekr.backend.service.AssistantClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.ResourceAccessException;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Ticket 04: qualifies the OpenAI-compatible assistant provider contract with synthetic
 * fixtures and a stub HTTP boundary (no real provider, no real user data).
 */
class AssistantProviderTests {

    private static final String MODEL = "nvidia/nemotron-3.5-lightning-30b-a3b";

    private HttpServer server;
    private String baseUrl;
    private final List<String> capturedRequests = new ArrayList<>();
    private final List<String> capturedAuthHeaders = new ArrayList<>();

    @BeforeEach
    void startStub() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        baseUrl = "http://127.0.0.1:" + server.getAddress().getPort() + "/v1";
    }

    @AfterEach
    void stopStub() {
        server.stop(0);
    }

    private void respond(int status, String body) {
        server.createContext("/v1/chat/completions", exchange -> {
            capturedRequests.add(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
            capturedAuthHeaders.add(exchange.getRequestHeaders().getFirst("Authorization"));
            byte[] out = body.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(status, out.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(out);
            }
        });
        server.start();
    }

    private AssistantClient client() {
        AssistantProperties properties = new AssistantProperties();
        properties.setBaseUrl(baseUrl);
        properties.setApiKey("nvapi-test-key");
        properties.setModel(MODEL);
        return new AssistantClient(properties, JsonMapper.builder().build());
    }

    private static String fixture(String name) throws IOException {
        try (var in = AssistantProviderTests.class.getResourceAsStream("/fixtures/" + name)) {
            if (in == null) {
                throw new IOException("fixture not found on classpath: " + name);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    @Test
    void contextualReplyCarriesSyntheticTrackingFixture() throws IOException {
        respond(200, """
                {"choices":[{"message":{"role":"assistant",
                "content":"You logged 3 expenses totalling 1,250.00 MKD and 2 training sessions this week."}}]}
                """);
        String fixture = fixture("synthetic-tracking-week.json");

        var reply = client().chatCompletion(List.of(
                new ChatMessage("system", "Synthetic tracking context (test data only): " + fixture),
                new ChatMessage("user", "What did I spend this week?")), List.of());

        assertEquals("You logged 3 expenses totalling 1,250.00 MKD and 2 training sessions this week.", reply.content());
        assertTrue(reply.toolCalls().isEmpty());
        String sent = capturedRequests.get(0);
        assertTrue(sent.contains("\"model\":\"" + MODEL + "\""), "configured model must be sent");
        assertTrue(sent.contains("450.0"), "fixture expense must reach the model");
        assertTrue(sent.contains("trainingSessions"), "fixture context must reach the model");
        assertTrue(sent.contains("What did I spend this week?"), "user question must reach the model");
        assertTrue(!sent.contains("\"tools\""), "tools must be omitted when none are defined");
        assertEquals("Bearer nvapi-test-key", capturedAuthHeaders.get(0), "provider key goes in the Authorization header");
    }

    @Test
    void structuredToolRequestIsParsed() {
        respond(200, """
                {"choices":[{"message":{"role":"assistant","content":null,"tool_calls":[
                {"id":"call_1","type":"function","function":{"name":"log_expense",
                "arguments":"{\\"amount\\":450,\\"currency\\":\\"MKD\\",\\"date\\":\\"2026-12-20\\"}"}}]}}]}
                """);
        ToolSpec spec = new ToolSpec("function",
                new ToolSpec.Function("log_expense", "Log an expense", JsonMapper.builder().build().createObjectNode()));

        var reply = client().chatCompletion(
                List.of(new ChatMessage("user", "Log a 450 MKD food expense")), List.of(spec));

        assertNull(reply.content());
        assertEquals(1, reply.toolCalls().size());
        var call = reply.toolCalls().get(0);
        assertEquals("call_1", call.id());
        assertEquals("log_expense", call.name());
        assertEquals(450, call.arguments().get("amount").asInt());
        assertEquals("MKD", call.arguments().get("currency").asText());
        assertEquals("2026-12-20", call.arguments().get("date").asText());
        String sent = capturedRequests.get(0);
        assertTrue(sent.contains("\"tools\""), "tool surface must be sent when provided");
        assertTrue(sent.contains("\"log_expense\""), "tool definition name must be sent");
    }

    @Test
    void objectShapedArgumentsAreAccepted() {
        respond(200, """
                {"choices":[{"message":{"tool_calls":[
                {"id":"call_1","function":{"name":"log_expense","arguments":{"amount":450,"currency":"MKD"}}}]}}]}
                """);

        var reply = client().chatCompletion(
                List.of(new ChatMessage("user", "Log a 450 MKD food expense")), List.of());

        var arguments = reply.toolCalls().get(0).arguments();
        assertEquals(450, arguments.get("amount").asInt());
        assertEquals("MKD", arguments.get("currency").asText());
    }

    @Test
    void hungProviderTimesOut() {
        server.createContext("/v1/chat/completions", exchange -> {
            try {
                Thread.sleep(2_000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            exchange.sendResponseHeaders(500, -1);
            exchange.close();
        });
        server.start();

        AssistantProperties properties = new AssistantProperties();
        properties.setBaseUrl(baseUrl);
        properties.setApiKey("nvapi-test-key");
        properties.setModel(MODEL);
        AssistantClient client = new AssistantClient(properties, JsonMapper.builder().build(),
                Duration.ofSeconds(1), Duration.ofMillis(200));

        assertThrows(ResourceAccessException.class, () -> client.chatCompletion(
                List.of(new ChatMessage("user", "Hi")), List.of()));
    }

    @Test
    void invalidToolCallArgumentsAreRejected() {
        respond(200, """
                {"choices":[{"message":{"tool_calls":[
                {"id":"call_1","function":{"name":"log_expense","arguments":"{not json"}}]}}]}
                """);

        assertThrows(AssistantInvalidResponseException.class, () -> client().chatCompletion(
                List.of(new ChatMessage("user", "Log an expense")), List.of()));
    }

    @Test
    void toolCallWithoutNameIsRejected() {
        respond(200, """
                {"choices":[{"message":{"tool_calls":[
                {"id":"call_1","function":{"arguments":"{}"}}]}}]}
                """);

        assertThrows(AssistantInvalidResponseException.class, () -> client().chatCompletion(
                List.of(new ChatMessage("user", "Log an expense")), List.of()));
    }

    @Test
    void responseWithoutChoicesIsInvalid() {
        respond(200, "{}");

        assertThrows(AssistantInvalidResponseException.class, () -> client().chatCompletion(
                List.of(new ChatMessage("user", "Hi")), List.of()));
    }

    @Test
    void rateLimitedProviderSurfaces429() {
        respond(429, "{\"error\":\"rate limit exceeded\"}");

        var ex = assertThrows(AssistantProviderException.class, () -> client().chatCompletion(
                List.of(new ChatMessage("user", "Hi")), List.of()));
        assertEquals(429, ex.getStatus());
    }

    @Test
    void serverErrorSurfaces500() {
        respond(500, "{\"error\":\"upstream error\"}");

        var ex = assertThrows(AssistantProviderException.class, () -> client().chatCompletion(
                List.of(new ChatMessage("user", "Hi")), List.of()));
        assertEquals(500, ex.getStatus());
    }
}