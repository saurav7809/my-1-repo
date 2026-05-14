package org.example.autoscalingplatform.model.enums;

public enum LoadIntensity {
    LOW(10.0, 50),
    MEDIUM(20.0, 100),
    HIGH(30.0, 200),
    CRITICAL(50.0, 500);

    private final double cpuImpact;
    private final int requestRateImpact;

    LoadIntensity(double cpuImpact, int requestRateImpact) {
        this.cpuImpact = cpuImpact;
        this.requestRateImpact = requestRateImpact;
    }

    public double getCpuImpact() {
        return cpuImpact;
    }

    public int getRequestRateImpact() {
        return requestRateImpact;
    }
}