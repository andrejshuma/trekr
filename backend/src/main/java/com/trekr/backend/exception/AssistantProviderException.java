package com.trekr.backend.exception;

/** The assistant provider answered with a non-success status (429 rate limit, 5xx, bad key, …). */
public class AssistantProviderException extends RuntimeException {

    private final int status;

    public AssistantProviderException(int status, String message) {
        super(message);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}