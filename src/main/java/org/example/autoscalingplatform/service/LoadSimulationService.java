package org.example.autoscalingplatform.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.autoscalingplatform.model.enums.LoadIntensity;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoadSimulationService {

    private final MetricsService metricsService;
    private final ScalingService scalingService;

    /**
     * Simulate load with intensity
     */
    public void simulateLoad(LoadIntensity intensity) {
        metricsService.simulateLoad(intensity);
        log.info("🔥 Load simulation applied: {}", intensity);
    }

    /**
     * Get current instance count
     */
    public int getInstanceCount() {
        return scalingService.getCurrentInstances();
    }

    /**
     * Apply stress test using CRITICAL load
     */
    public void applyStressTest() {
        metricsService.simulateLoad(LoadIntensity.CRITICAL);  // ✅ Now this will work
        log.warn("⚠️ Stress test applied - System under critical load");
    }

    /**
     * Reset load to normal
     */
    public void resetLoad() {
        metricsService.resetMetrics();
        log.info("🔄 Load reset to normal");
    }
}