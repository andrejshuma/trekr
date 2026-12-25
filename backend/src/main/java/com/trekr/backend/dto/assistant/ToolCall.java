package com.trekr.backend.dto.assistant;

import tools.jackson.databind.JsonNode;

/** A structured tool request from the model; arguments are parsed JSON, validated by the caller. */
public record ToolCall(String id, String name, JsonNode arguments) {
}