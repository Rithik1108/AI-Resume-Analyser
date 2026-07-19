package com.rithik.airesumeanalyser.Exception;

public class GeminiIntegrationException extends RuntimeException {

    public GeminiIntegrationException(String message) {
        super(message);
    }

    public GeminiIntegrationException(String message, Throwable cause) {
        super(message, cause);
    }
}