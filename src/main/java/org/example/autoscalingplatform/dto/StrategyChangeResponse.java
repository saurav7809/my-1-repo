
package org.example.autoscalingplatform.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StrategyChangeResponse {
    private String action;
    private ScalingStrategy previousStrategy;
    private ScalingStrategy newStrategy;
    private int previousInstances;
    private int currentInstances;
    private String recommendation;
}