package com.trekr.backend.exception;

/** The provider answered 2xx but the payload is unusable: missing choices, or a tool call with invalid arguments. */
public class AssistantInvalidResponseException extends RuntimeException {

    public AssistantInvalidResponseException(String message) {
        super(message);
    }
}