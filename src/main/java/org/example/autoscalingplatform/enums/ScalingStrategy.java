package org.example.autoscalingplatform.model.enums;

public enum ScalingStrategy {
    THRESHOLD_BASED(2, "Scales based on CPU/Memory thresholds"),
    PREDICTIVE(3, "AI-powered predictive scaling"),
    REACTIVE(1, "Reactive scaling on current load"),
    SCHEDULE_BASED(4, "Time-based scheduled scaling"),
    MANUAL(1, "Manual scaling control");

    private final int recommendedInstances;
    private final String description;

    ScalingStrategy(int recommendedInstances, String description) {
        this.recommendedInstances = recommendedInstances;
        this.description = description;
    }

    public int getRecommendedInstances() {
        return recommendedInstances;
    }

    public String getDescription() {
        return description;
    }
}