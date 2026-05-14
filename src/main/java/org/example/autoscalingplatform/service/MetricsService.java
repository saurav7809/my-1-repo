package org.example.autoscalingplatform.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.autoscalingplatform.config.MetricsSimulationConfig;
import org.example.autoscalingplatform.dao.MetricsRepository;
import org.example.autoscalingplatform.helper.MetricsCalculator;
import org.example.autoscalingplatform.model.dto.MetricsResponse;
import org.example.autoscalingplatform.model.entity.MetricsEntity;
import org.example.autoscalingplatform.model.enums.LoadIntensity;
import org.example.autoscalingplatform.model.enums.LoadProfile;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MetricsService {

    private final MetricsRepository metricsRepository;
    private final MetricsSimulationConfig config;
    private final Random random = new Random();

    // Current state variables
    private double currentCpu;
    private double currentMemory;
    private int currentRequestRate;
    private double currentResponseTime;

    // ✅ NEW: Track current load intensity
    private LoadIntensity currentIntensity = LoadIntensity.LOW;
    private boolean isLoadProfileActive = false;

    @PostConstruct
    public void initialize() {
        resetToInitialState();
        log.info("🎯 MetricsService initialized with simulation mode: {}", config.isEnabled());
        log.info("📊 Initial values - CPU: {}%, Memory: {}%, Request Rate: {}/s",
                currentCpu, currentMemory, currentRequestRate);
    }

    /**
     * Get current metrics based on instance count and strategy
     */
    public MetricsResponse getCurrentMetrics(int instances, ScalingStrategy strategy) {
        if (config.isEnabled()) {
            // ✅ FIXED: Only apply small variations, don't recalculate from scratch
            if (!isLoadProfileActive) {
                applySmallVariations(instances);
            }
        } else {
            log.warn("⚠️ Real metrics collection not implemented. Using simulation.");
            applySmallVariations(instances);
        }

        MetricsEntity entity = createMetricsEntity(instances, strategy);
        metricsRepository.save(entity);

        log.debug("📈 Metrics - CPU: {:.1f}%, Memory: {:.1f}%, Instances: {}, Intensity: {}",
                currentCpu, currentMemory, instances, currentIntensity);

        return toDto(entity);
    }

    /**
     * ✅ FIXED: Apply small random variations without changing base load
     */
    private void applySmallVariations(int instances) {
        // Apply tiny variations (±2%)
        double cpuVariation = (random.nextDouble() - 0.5) * 4;
        double memoryVariation = (random.nextDouble() - 0.5) * 4;

        // Apply instance impact
        double instanceEffect = (instances - 1) * config.getCpu().getInstanceImpact();

        currentCpu = MetricsCalculator.clamp(
                currentCpu + cpuVariation - instanceEffect,
                config.getCpu().getMin(),
                config.getCpu().getMax()
        );

        currentMemory = MetricsCalculator.clamp(
                currentMemory + memoryVariation - (instanceEffect * 0.8),
                config.getMemory().getMin(),
                config.getMemory().getMax()
        );

        currentResponseTime = calculateResponseTime(currentCpu);
    }

    /**
     * ✅ FIXED: Simulate load with specific intensity - APPLIES AND MAINTAINS
     */
    public void simulateLoad(LoadIntensity intensity) {
        currentIntensity = intensity;
        isLoadProfileActive = false; // Clear any profile

        // ✅ SET base values based on intensity
        switch (intensity) {
            case LOW -> {
                currentCpu = 30.0 + (random.nextDouble() * 10);  // 30-40%
                currentMemory = 35.0 + (random.nextDouble() * 10); // 35-45%
                currentRequestRate = 100 + random.nextInt(50);
            }
            case MEDIUM -> {
                currentCpu = 50.0 + (random.nextDouble() * 10);  // 50-60%
                currentMemory = 55.0 + (random.nextDouble() * 10); // 55-65%
                currentRequestRate = 300 + random.nextInt(100);
            }
            case HIGH -> {
                currentCpu = 70.0 + (random.nextDouble() * 10);  // 70-80%
                currentMemory = 75.0 + (random.nextDouble() * 10); // 75-85%
                currentRequestRate = 800 + random.nextInt(200);
            }
            case CRITICAL -> {
                currentCpu = 85.0 + (random.nextDouble() * 10);  // 85-95%
                currentMemory = 88.0 + (random.nextDouble() * 10); // 88-98%
                currentRequestRate = 1500 + random.nextInt(500);
            }
        }

        currentResponseTime = calculateResponseTime(currentCpu);

        log.info("🔥 Load intensity applied: {} - CPU: {:.1f}%, Memory: {:.1f}%, Requests: {}/s",
                intensity, currentCpu, currentMemory, currentRequestRate);
    }

    /**
     * ✅ FIXED: Apply predefined load profile - SETS AND MAINTAINS
     */
    public void applyLoadProfile(LoadProfile profile) {
        isLoadProfileActive = true;

        // Set exact values from profile
        currentCpu = profile.getTargetCpu();
        currentMemory = profile.getTargetMemory();
        currentRequestRate = profile.getTargetRequestRate();
        currentResponseTime = calculateResponseTime(currentCpu);

        log.info("📊 Load profile applied: {} - {}", profile.name(), profile.getDescription());
        log.info("   CPU: {:.1f}%, Memory: {:.1f}%, Request Rate: {}/s",
                currentCpu, currentMemory, currentRequestRate);
    }

    /**
     * Calculate response time based on CPU usage
     */
    private double calculateResponseTime(double cpu) {
        double baseTime = config.getResponseTime().getBase();
        double cpuImpact = cpu * config.getResponseTime().getCpuFactor();
        double randomVariation = random.nextDouble() * 20;

        return MetricsCalculator.round(baseTime + cpuImpact + randomVariation);
    }

    /**
     * Get recent metrics history (last 100)
     */
    public List<MetricsResponse> getRecentMetrics() {
        return metricsRepository.findTop100ByOrderByTimestampDesc()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Reset metrics to initial state
     */
    public void resetMetrics() {
        resetToInitialState();
        isLoadProfileActive = false;
        currentIntensity = LoadIntensity.LOW;
        log.info("🔄 Metrics reset to initial state - CPU: {}%, Memory: {}%",
                currentCpu, currentMemory);
    }

    /**
     * Reset all metrics to initial configured values
     */
    private void resetToInitialState() {
        currentCpu = config.getInitial().getCpu();
        currentMemory = config.getInitial().getMemory();
        currentRequestRate = config.getInitial().getRequestRate();
        currentResponseTime = config.getInitial().getResponseTime();
    }

    /**
     * Create metrics entity from current state
     */
    private MetricsEntity createMetricsEntity(int instances, ScalingStrategy strategy) {
        MetricsEntity entity = new MetricsEntity();
        entity.setCpuUsage(MetricsCalculator.round(currentCpu));
        entity.setMemoryUsage(MetricsCalculator.round(currentMemory));
        entity.setRequestRate(currentRequestRate);
        entity.setResponseTime(MetricsCalculator.round(currentResponseTime));
        entity.setActiveInstances(instances);
        entity.setStrategy(strategy);
        entity.setTimestamp(LocalDateTime.now());
        return entity;
    }

    /**
     * Convert entity to DTO
     */
    private MetricsResponse toDto(MetricsEntity entity) {
        return new MetricsResponse(
                entity.getCpuUsage(),
                entity.getMemoryUsage(),
                entity.getRequestRate(),
                entity.getResponseTime(),
                entity.getActiveInstances(),
                entity.getStrategy(),
                System.currentTimeMillis()
        );
    }

    /**
     * Get current simulation configuration
     */
    public MetricsSimulationConfig getConfig() {
        return config;
    }

    /**
     * Get current CPU usage
     */
    public double getCurrentCpu() {
        return currentCpu;
    }

    /**
     * Get current memory usage
     */
    public double getCurrentMemory() {
        return currentMemory;
    }

    /**
     * Get current request rate
     */
    public int getCurrentRequestRate() {
        return currentRequestRate;
    }

    /**
     * Get current load intensity
     */
    public LoadIntensity getCurrentIntensity() {
        return currentIntensity;
    }
}