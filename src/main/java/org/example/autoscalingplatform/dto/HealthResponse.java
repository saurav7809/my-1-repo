package org.example.autoscalingplatform.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HealthResponse {
    private String status;
    private long uptime;
    private int activeInstances;
    private String version;

    public HealthResponse(String status) {
        this.status = status;
    }
}