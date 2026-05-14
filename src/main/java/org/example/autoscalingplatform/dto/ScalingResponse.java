package org.example.autoscalingplatform.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScalingResponse {
    private boolean success;
    private String message;
    private Integer currentInstances;
    private Long timestamp;

    public static ScalingResponse success(String message, Integer instances) {
        return new ScalingResponse(true, message, instances, System.currentTimeMillis());
    }

    public static ScalingResponse error(String message, Integer instances) {
        return new ScalingResponse(false, message, instances, System.currentTimeMillis());
    }
}