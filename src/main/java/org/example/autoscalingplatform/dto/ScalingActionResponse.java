package org.example.autoscalingplatform.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScalingActionResponse {
    private String action;
    private int currentInstances;
    private ScalingStrategy strategy;
    private String message;

    public ScalingActionResponse(String action, int currentInstances, ScalingStrategy strategy) {
        this.action = action;
        this.currentInstances = currentInstances;
        this.strategy = strategy;
    }
}
