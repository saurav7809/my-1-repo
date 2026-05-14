package org.example.autoscalingplatform.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.autoscalingplatform.config.MetricsSimulationConfig;
import org.example.autoscalingplatform.model.dto.*;
import org.example.autoscalingplatform.model.enums.LoadIntensity;
import org.example.autoscalingplatform.model.enums.LoadProfile;
import org.example.autoscalingplatform.service.MetricsService;
import org.example.autoscalingplatform.service.ScalingService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/metrics")
@RequiredArgsConstructor
@Tag(name = "Metrics Controller", description = "APIs for monitoring and simulating system metrics")
public class MetricsController {

    private final MetricsService metricsService;
    private final ScalingService scalingService;

    @GetMapping("/current")
    @Operation(summary = "Get current system metrics",
            description = "Returns current CPU, memory, request rate, and response time metrics")
    public ApiResponse<MetricsResponse> getCurrentMetrics() {
        int currentInstances = scalingService.getCurrentInstances();
        var currentStrategy = scalingService.getCurrentStrategy();

        MetricsResponse metrics = metricsService.getCurrentMetrics(currentInstances, currentStrategy);
        return ApiResponse.success(metrics);
    }

    @GetMapping("/history")
    @Operation(summary = "Get metrics history",
            description = "Returns the last 100 metrics records")
    public ApiResponse<List<MetricsResponse>> getHistory() {
        List<MetricsResponse> history = metricsService.getRecentMetrics();
        return ApiResponse.success(history);
    }

    @PostMapping("/simulate-load")
    @Operation(summary = "Simulate load on the system",
            description = "Simulates load with specified intensity (LOW, MEDIUM, HIGH, CRITICAL)")
    public ApiResponse<String> simulateLoad(@RequestParam(defaultValue = "MEDIUM") LoadIntensity intensity) {
        metricsService.simulateLoad(intensity);
        String message = "Load simulation applied with intensity: " + intensity;
        return ApiResponse.success(message);
    }

    @PostMapping("/load-profile")
    @Operation(summary = "Apply predefined load profile",
            description = "Apply a predefined load profile (IDLE, LOW, MEDIUM, HIGH, CRITICAL, SPIKE)")
    public ApiResponse<String> applyLoadProfile(@RequestParam LoadProfile profile) {
        metricsService.applyLoadProfile(profile);
        String message = "Load profile applied: " + profile.name() + " - " + profile.getDescription();
        return ApiResponse.success(message);
    }

    @GetMapping("/load-profiles")
    @Operation(summary = "Get available load profiles",
            description = "Returns all available load profiles with their descriptions")
    public ApiResponse<List<LoadProfileInfo>> getLoadProfiles() {
        List<LoadProfileInfo> profiles = new ArrayList<>();

        for (LoadProfile profile : LoadProfile.values()) {
            LoadProfileInfo info = new LoadProfileInfo(
                    profile.name(),
                    profile.getDescription(),
                    profile.getTargetCpu(),
                    profile.getTargetMemory(),
                    profile.getTargetRequestRate()
            );
            profiles.add(info);
        }

        return ApiResponse.success(profiles);
    }

    @GetMapping("/config")
    @Operation(summary = "Get current metrics configuration",
            description = "Returns the current simulation configuration settings")
    public ApiResponse<MetricsSimulationConfig> getConfiguration() {
        MetricsSimulationConfig config = metricsService.getConfig();
        return ApiResponse.success(config);
    }

    @PostMapping("/reset")
    @Operation(summary = "Reset metrics to initial state",
            description = "Resets all metrics to their initial configured values")
    public ApiResponse<String> reset() {
        metricsService.resetMetrics();
        return ApiResponse.success("Metrics reset to initial state");
    }
}