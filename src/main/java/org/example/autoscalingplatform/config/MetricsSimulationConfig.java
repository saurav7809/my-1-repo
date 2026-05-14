package org.example.autoscalingplatform.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "metrics.simulation")
public class MetricsSimulationConfig {

    private boolean enabled = true;

    private Initial initial = new Initial();
    private Cpu cpu = new Cpu();
    private Memory memory = new Memory();
    private RequestRate requestRate = new RequestRate();
    private ResponseTime responseTime = new ResponseTime();
    private Scheduler scheduler = new Scheduler();

    @Data
    public static class Initial {
        private double cpu = 30.0;
        private double memory = 40.0;
        private int requestRate = 100;
        private double responseTime = 50.0;
    }

    @Data
    public static class Cpu {
        private double variationRange = 15.0;
        private double instanceImpact = 2.0;
        private double min = 10.0;
        private double max = 95.0;
    }

    @Data
    public static class Memory {
        private double variationRange = 10.0;
        private double instanceImpact = 1.5;
        private double min = 20.0;
        private double max = 90.0;
    }

    @Data
    public static class RequestRate {
        private int variationRange = 45;
        private int min = 50;
    }

    @Data
    public static class ResponseTime {
        private double base = 50.0;
        private double cpuFactor = 0.5;
    }

    @Data
    public static class Scheduler {
        private boolean enabled = false;
        private long interval = 10000;
    }
}