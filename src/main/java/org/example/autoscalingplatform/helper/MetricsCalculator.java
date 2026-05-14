package org.example.autoscalingplatform.helper;

public class MetricsCalculator {

    public static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public static double roundToDecimal(double value, int places) {
        double multiplier = Math.pow(10, places);
        return Math.round(value * multiplier) / multiplier;
    }

    public static double calculateCpuImpact(int instances) {
        return instances * 2.0;
    }

    public static double calculateMemoryImpact(int instances) {
        return instances * 1.5;
    }

    public static double calculatePerformanceScore(double avgCpu, double avgResponseTime) {
        double cpuScore = 100 - Math.abs(avgCpu - 60);
        double responseScore = 100 - (avgResponseTime / 2);
        return (cpuScore + responseScore) / 2;
    }

    public static double calculateCostEfficiency(double avgInstances, int scalingActions) {
        return avgInstances + (scalingActions * 0.1);
    }

    public static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    private MetricsCalculator() {
        throw new IllegalStateException("Utility class");
    }
}