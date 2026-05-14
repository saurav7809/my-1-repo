package org.example.autoscalingplatform.constants;

public class AppConstants {

    // Scaling Limits
    public static final int MAX_INSTANCES = 10;
    public static final int MIN_INSTANCES = 1;
    public static final int DEFAULT_INSTANCES = 2;

    // CPU Thresholds (%)
    public static final double CPU_SCALE_UP_THRESHOLD = 70.0;
    public static final double CPU_SCALE_DOWN_THRESHOLD = 30.0;

    // Memory Thresholds (%)
    public static final double MEMORY_SCALE_UP_THRESHOLD = 75.0;
    public static final double MEMORY_SCALE_DOWN_THRESHOLD = 35.0;

    // Response Time Thresholds (ms)
    public static final double RESPONSE_TIME_SCALE_UP = 100.0;
    public static final double RESPONSE_TIME_SCALE_DOWN = 60.0;

    // Request Rate Thresholds (req/sec)
    public static final int REQUEST_RATE_SCALE_UP = 300;
    public static final int REQUEST_RATE_SCALE_DOWN = 150;

    // Cooldown Period
    public static final int COOLDOWN_SECONDS = 30;

    // Metrics Configuration
    public static final int MAX_METRICS_HISTORY = 100;
    public static final int METRICS_RETENTION_HOURS = 24;

    // Load Simulation
    public static final int HIGH_LOAD_CPU_INCREASE = 20;
    public static final int MEDIUM_LOAD_CPU_INCREASE = 10;
    public static final int LOW_LOAD_CPU_DECREASE = 10;

    // API Response Messages
    public static final String SCALE_UP_SUCCESS = "Scaled up successfully";
    public static final String SCALE_DOWN_SUCCESS = "Scaled down successfully";
    public static final String MAX_INSTANCES_REACHED = "Maximum instances limit reached";
    public static final String MIN_INSTANCES_REACHED = "Minimum instances limit reached";
    public static final String COOLDOWN_ACTIVE = "Cooldown period active, please wait";
    public static final String STRATEGY_CHANGED = "Scaling strategy changed successfully";

    private AppConstants() {
        throw new IllegalStateException("Utility class");
    }
}