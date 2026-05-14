package org.example.autoscalingplatform.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoadProfileInfo {
    private String name;
    private String description;
    private double targetCpu;
    private double targetMemory;
    private int targetRequestRate;
}