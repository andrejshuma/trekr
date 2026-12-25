package com.trekr.backend.dto.assistant;

import java.util.List;

/** Either a content answer or structured tool requests (or both), per the OpenAI chat-completions shape. */
public record AssistantReply(String content, List<ToolCall> toolCalls) {
}