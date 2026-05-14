
package org.example.autoscalingplatform.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScalingStatusResponse {
    private int currentInstances;
    private ScalingStrategy strategy;
    private String status;
}