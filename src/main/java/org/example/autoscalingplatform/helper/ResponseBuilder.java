package org.example.autoscalingplatform.helper;

import org.example.autoscalingplatform.model.dto.ApiResponse;

public class ResponseBuilder {

    /**
     * Build success response with data
     */
    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.success(data);
    }

    /**
     * Build success response with data and message
     */
    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.success(data, message);  // ✅ Correct order: data, message
    }

    /**
     * Build error response
     */
    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.error(message);
    }
}