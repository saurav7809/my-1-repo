package org.example.autoscalingplatform.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.autoscalingplatform.model.dto.ApiResponse;
import org.example.autoscalingplatform.model.dto.HealthResponse;
import org.example.autoscalingplatform.service.ScalingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.management.ManagementFactory;

@RestController
@RequestMapping
@RequiredArgsConstructor
@Tag(name = "Health Controller", description = "System health check endpoints")
public class HealthController {

    private final ScalingService scalingService;

    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Check if the application is running")
    public ApiResponse<HealthResponse> health() {
        long uptime = ManagementFactory.getRuntimeMXBean().getUptime();

        HealthResponse health = new HealthResponse(
                "UP",
                uptime,
                scalingService.getCurrentInstances(),
                "1.0.0"
        );

        return ApiResponse.success(health);
    }
}