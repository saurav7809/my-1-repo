package org.example.autoscalingplatform.service;

import lombok.RequiredArgsConstructor;
import org.example.autoscalingplatform.dao.MetricsRepository;
import org.example.autoscalingplatform.dao.ScalingEventRepository;
import org.example.autoscalingplatform.helper.MetricsCalculator;
import org.example.autoscalingplatform.model.dto.PerformanceResultDto;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StrategyEvaluationService {

    private final MetricsRepository metricsRepository;
    private final ScalingEventRepository eventRepository;

    public List<PerformanceResultDto> evaluateAllStrategies() {
        return Arrays.stream(ScalingStrategy.values())
                .map(this::evaluateStrategy)
                .collect(Collectors.toList());
    }

    public PerformanceResultDto evaluateStrategy(ScalingStrategy strategy) {
        Double avgCpu = metricsRepository.findAverageCpuByStrategy(strategy);
        Double avgResponseTime = metricsRepository.findAverageResponseTimeByStrategy(strategy);
        Long scalingActions = eventRepository.countScalingActionsByStrategy(strategy);

        avgCpu = avgCpu != null ? avgCpu : 50.0;
        avgResponseTime = avgResponseTime != null ? avgResponseTime : 75.0;
        scalingActions = scalingActions != null ? scalingActions : 0L;

        double performanceScore = MetricsCalculator.calculatePerformanceScore(avgCpu, avgResponseTime);
        double costEfficiency = MetricsCalculator.calculateCostEfficiency(2.5, scalingActions.intValue());

        return new PerformanceResultDto(
                strategy,
                MetricsCalculator.round(avgCpu),
                65.0,
                MetricsCalculator.round(avgResponseTime),
                scalingActions.intValue(),
                MetricsCalculator.round(costEfficiency),
                MetricsCalculator.round(performanceScore)
        );
    }
}