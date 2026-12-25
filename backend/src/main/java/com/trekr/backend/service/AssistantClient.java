package com.trekr.backend.service;

import com.trekr.backend.config.AssistantProperties;
import com.trekr.backend.dto.assistant.AssistantReply;
import com.trekr.backend.dto.assistant.ChatMessage;
import com.trekr.backend.dto.assistant.ToolCall;
import com.trekr.backend.dto.assistant.ToolSpec;
import com.trekr.backend.exception.AssistantInvalidResponseException;
import com.trekr.backend.exception.AssistantProviderException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * OpenAI-compatible chat-completions client for the Trekr assistant (ticket 04).
 * The provider is pure server configuration — base URL, key, and model come from
 * {@link AssistantProperties}; see .scratch/phase-2/assistant-provider.md.
 */
@Service
public class AssistantClient {

    private static final Duration CONNECT_TIMEOUT = Duration.ofSeconds(10);
    private static final Duration READ_TIMEOUT = Duration.ofSeconds(60);

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final String model;

    @Autowired
    public AssistantClient(AssistantProperties properties, ObjectMapper objectMapper) {
        this(properties, objectMapper, CONNECT_TIMEOUT, READ_TIMEOUT);
    }

    public AssistantClient(AssistantProperties properties, ObjectMapper objectMapper,
                           Duration connectTimeout, Duration readTimeout) {
        this.objectMapper = objectMapper;
        this.model = properties.getModel();
        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(
                HttpClient.newBuilder().connectTimeout(connectTimeout).build());
        requestFactory.setReadTimeout(readTimeout);
        this.restClient = RestClient.builder()
                .baseUrl(properties.getBaseUrl())
                .requestFactory(requestFactory)
                .defaultHeader("Authorization", "Bearer " + properties.getApiKey())
                .build();
    }

    public AssistantReply chatCompletion(List<ChatMessage> messages, List<ToolSpec> tools) {
        Map<String, Object> request = new LinkedHashMap<>();
        request.put("model", model);
        request.put("messages", messages);
        if (tools != null && !tools.isEmpty()) {
            request.put("tools", tools);
        }
        JsonNode response;
        try {
            response = restClient.post()
                    .uri("/chat/completions")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .onStatus(status -> !status.is2xxSuccessful(), (req, res) -> {
                        throw new AssistantProviderException(res.getStatusCode().value(),
                                "assistant provider returned " + res.getStatusCode().value());
                    })
                    .body(JsonNode.class);
        } catch (ResourceAccessException e) {
            throw e;
        } catch (RestClientException e) {
            throw new AssistantInvalidResponseException("assistant response body could not be read");
        }
        return parseReply(response);
    }

    private AssistantReply parseReply(JsonNode response) {
        if (response == null) {
            throw new AssistantInvalidResponseException("assistant response body is empty");
        }
        JsonNode message = response.path("choices").path(0).path("message");
        if (message.isMissingNode()) {
            throw new AssistantInvalidResponseException("assistant response has no choices[0].message");
        }
        JsonNode contentNode = message.get("content");
        String content = contentNode == null || contentNode.isNull() ? null : contentNode.asText();
        List<ToolCall> toolCalls = new ArrayList<>();
        for (JsonNode toolCallNode : message.path("tool_calls")) {
            JsonNode function = toolCallNode.path("function");
            if (!function.hasNonNull("name")) {
                throw new AssistantInvalidResponseException("tool call is missing function name");
            }
            String name = function.get("name").asText();
            JsonNode argumentsNode = function.get("arguments");
            JsonNode arguments;
            if (argumentsNode != null && argumentsNode.isObject()) {
                arguments = argumentsNode;
            } else if (argumentsNode == null || argumentsNode.isNull()
                    || argumentsNode.asText().isBlank()) {
                arguments = objectMapper.createObjectNode();
            } else {
                try {
                    arguments = objectMapper.readTree(argumentsNode.asText());
                } catch (RuntimeException e) {
                    throw new AssistantInvalidResponseException(
                            "tool call '" + name + "' has invalid arguments JSON");
                }
            }
            String id = toolCallNode.hasNonNull("id") ? toolCallNode.get("id").asText() : null;
            toolCalls.add(new ToolCall(id, name, arguments));
        }
        return new AssistantReply(content, List.copyOf(toolCalls));
    }
}