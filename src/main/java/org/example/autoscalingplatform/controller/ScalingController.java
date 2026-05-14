package org.example.autoscalingplatform.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.autoscalingplatform.model.dto.*;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;
import org.example.autoscalingplatform.service.ScalingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/scale")
@RequiredArgsConstructor
@Tag(name = "Scaling Controller", description = "APIs for manual and automatic scaling")
public class ScalingController {

    private final ScalingService scalingService;

    @PostMapping("/up")
    @Operation(summary = "Scale up", description = "Increase number of instances by 1")
    public ApiResponse<ScalingActionResponse> scaleUp() {
        scalingService.scaleUp();

        ScalingActionResponse response = new ScalingActionResponse(
                "SCALE_UP",
                scalingService.getCurrentInstances(),
                scalingService.getCurrentStrategy(),
                "Scaled up to " + scalingService.getCurrentInstances() + " instances"
        );

        return ApiResponse.success(response);
    }

    @PostMapping("/down")
    @Operation(summary = "Scale down", description = "Decrease number of instances by 1 (minimum 1)")
    public ApiResponse<ScalingActionResponse> scaleDown() {
        int beforeInstances = scalingService.getCurrentInstances();
        scalingService.scaleDown();

        String message = beforeInstances == 1 ?
                "Cannot scale down below 1 instance" :
                "Scaled down to " + scalingService.getCurrentInstances() + " instances";

        ScalingActionResponse response = new ScalingActionResponse(
                "SCALE_DOWN",
                scalingService.getCurrentInstances(),
                scalingService.getCurrentStrategy(),
                message
        );

        return ApiResponse.success(response);
    }

    @GetMapping("/status")
    @Operation(summary = "Get scaling status", description = "Returns current instances and strategy")
    public ApiResponse<ScalingStatusResponse> getStatus() {
        ScalingStatusResponse status = new ScalingStatusResponse(
                scalingService.getCurrentInstances(),
                scalingService.getCurrentStrategy(),
                "RUNNING"
        );

        return ApiResponse.success(status);
    }

    @PostMapping("/strategy")
    @Operation(summary = "Change scaling strategy",
            description = "Change the scaling strategy and auto-adjust instances")
    public ApiResponse<StrategyChangeResponse> setStrategy(@RequestParam ScalingStrategy strategy) {
        int previousInstances = scalingService.getCurrentInstances();
        ScalingStrategy previousStrategy = scalingService.getCurrentStrategy();

        scalingService.setCurrentStrategy(strategy);
        int newInstances = getRecommendedInstancesForStrategy(strategy);
        scalingService.setCurrentInstances(newInstances);

        StrategyChangeResponse response = new StrategyChangeResponse(
                "STRATEGY_CHANGED",
                previousStrategy,
                strategy,
                previousInstances,
                scalingService.getCurrentInstances(),
                getStrategyDescription(strategy)
        );

        return ApiResponse.success(response);
    }

    @PostMapping("/reset")
    @Operation(summary = "Reset scaling", description = "Reset to 1 instance and THRESHOLD_BASED strategy")
    public ApiResponse<ScalingActionResponse> reset() {
        scalingService.reset();

        ScalingActionResponse response = new ScalingActionResponse(
                "RESET",
                scalingService.getCurrentInstances(),
                scalingService.getCurrentStrategy(),
                "System reset to initial state"
        );

        return ApiResponse.success(response);
    }

    private int getRecommendedInstancesForStrategy(ScalingStrategy strategy) {
        return switch (strategy) {
            case THRESHOLD_BASED -> 2;
            case REACTIVE -> 1;
            case PREDICTIVE -> 3;
            case SCHEDULE_BASED -> 4;
            case MANUAL -> 1;
        };
    }

    private String getStrategyDescription(ScalingStrategy strategy) {
        return switch (strategy) {
            case THRESHOLD_BASED -> "Scales when CPU/Memory crosses threshold (2 instances)";
            case REACTIVE -> "Scales only when current load is high (1 instance)";
            case PREDICTIVE -> "AI predicts future load and scales proactively (3 instances)";
            case SCHEDULE_BASED -> "Pre-scheduled scaling for known traffic patterns (4 instances)";
            case MANUAL -> "Manual scaling control by operator (1 instance)";
        };
    }
}