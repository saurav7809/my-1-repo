package org.example.autoscalingplatform.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerformanceResultDto {
    private ScalingStrategy strategy;
    private Double averageCpu;
    private Double averageMemory;
    private Double averageResponseTime;
    private Integer totalScalingActions;
    private Double costEfficiency;
    private Double performanceScore;
}