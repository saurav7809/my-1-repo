package org.example.autoscalingplatform.exception;

public class ScalingException extends RuntimeException {

    public ScalingException(String message) {
        super(message);
    }

    public ScalingException(String message, Throwable cause) {
        super(message, cause);
    }
}