package com.trekr.backend.dto.assistant;

import tools.jackson.databind.JsonNode;

/** OpenAI-compatible tool definition sent in the {@code tools} array. */
public record ToolSpec(String type, Function function) {

    public record Function(String name, String description, JsonNode parameters) {
    }
}