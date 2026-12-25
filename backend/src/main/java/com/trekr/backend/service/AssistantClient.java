package com.trekr.backend.service;

import com.trekr.backend.config.AssistantProperties;
import com.trekr.backend.dto.assistant.AssistantReply;
import com.trekr.backend.dto.assistant.ChatMessage;
import com.trekr.backend.dto.assistant.ToolCall;
import com.trekr.backend.dto.assistant.ToolSpec;
import com.trekr.backend.exception.AssistantInvalidResponseException;
import com.trekr.backend.exception.AssistantProviderException;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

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

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final String model;

    public AssistantClient(AssistantProperties properties, ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.model = properties.getModel();
        this.restClient = RestClient.builder()
                .baseUrl(properties.getBaseUrl())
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
        JsonNode response = restClient.post()
                .uri("/chat/completions")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .onStatus(status -> !status.is2xxSuccessful(), (req, res) -> {
                    throw new AssistantProviderException(res.getStatusCode().value(),
                            "assistant provider returned " + res.getStatusCode().value());
                })
                .body(JsonNode.class);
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
            String argumentsText = function.hasNonNull("arguments") ? function.get("arguments").asText() : "";
            JsonNode arguments;
            if (argumentsText.isBlank()) {
                arguments = objectMapper.createObjectNode();
            } else {
                try {
                    arguments = objectMapper.readTree(argumentsText);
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