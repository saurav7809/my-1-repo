package org.example.autoscalingplatform.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetricsResponse {
    private Double cpuUsage;
    private Double memoryUsage;
    private Integer requestRate;
    private Double responseTime;
    private Integer activeInstances;
    private ScalingStrategy strategy;
    private Long timestamp;
}