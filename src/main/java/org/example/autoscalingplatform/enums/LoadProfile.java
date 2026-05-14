package org.example.autoscalingplatform.model.enums;

public enum LoadProfile {
    IDLE(15.0, 25.0, 50, "Minimal load - System idle"),
    LOW(30.0, 40.0, 100, "Low load - Normal operation"),
    MEDIUM(50.0, 60.0, 500, "Medium load - Moderate traffic"),
    HIGH(75.0, 80.0, 1500, "High load - Heavy traffic"),
    CRITICAL(90.0, 95.0, 3000, "Critical load - System under stress"),
    SPIKE(95.0, 98.0, 5000, "Traffic spike - Emergency scaling needed");

    private final double targetCpu;
    private final double targetMemory;
    private final int targetRequestRate;
    private final String description;

    LoadProfile(double targetCpu, double targetMemory, int targetRequestRate, String description) {
        this.targetCpu = targetCpu;
        this.targetMemory = targetMemory;
        this.targetRequestRate = targetRequestRate;
        this.description = description;
    }

    public double getTargetCpu() {
        return targetCpu;
    }

    public double getTargetMemory() {
        return targetMemory;
    }

    public int getTargetRequestRate() {
        return targetRequestRate;
    }

    public String getDescription() {
        return description;
    }
}