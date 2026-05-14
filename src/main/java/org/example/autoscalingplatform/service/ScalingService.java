package org.example.autoscalingplatform.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ScalingService {

    // Current state
    private int currentInstances = 1;
    private ScalingStrategy currentStrategy = ScalingStrategy.THRESHOLD_BASED;

    /**
     * Get current number of instances
     */
    public int getCurrentInstances() {
        return currentInstances;
    }

    /**
     * Get current scaling strategy
     */
    public ScalingStrategy getCurrentStrategy() {
        return currentStrategy;
    }

    /**
     * Set current instances
     */
    public void setCurrentInstances(int instances) {
        this.currentInstances = instances;
        log.info("📊 Instances updated to: {}", instances);
    }

    /**
     * Set scaling strategy
     */
    public void setCurrentStrategy(ScalingStrategy strategy) {
        this.currentStrategy = strategy;
        log.info("🎯 Strategy changed to: {}", strategy);
    }

    /**
     * Scale up - increase instances
     */
    public void scaleUp() {
        currentInstances++;
        log.info("⬆️ Scaled UP to {} instances", currentInstances);
    }

    /**
     * Scale down - decrease instances (minimum 1)
     */
    public void scaleDown() {
        if (currentInstances > 1) {
            currentInstances--;
            log.info("⬇️ Scaled DOWN to {} instances", currentInstances);
        } else {
            log.warn("⚠️ Cannot scale down below 1 instance");
        }
    }

    /**
     * Reset to initial state
     */
    public void reset() {
        currentInstances = 1;
        currentStrategy = ScalingStrategy.THRESHOLD_BASED;
        log.info("🔄 Scaling reset to 1 instance, THRESHOLD_BASED strategy");
    }
}