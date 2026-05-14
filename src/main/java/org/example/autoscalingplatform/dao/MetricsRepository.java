package org.example.autoscalingplatform.dao;

import org.example.autoscalingplatform.model.entity.MetricsEntity;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MetricsRepository extends JpaRepository<MetricsEntity, Long> {

    List<MetricsEntity> findByTimestampBetween(LocalDateTime start, LocalDateTime end);

    List<MetricsEntity> findByStrategy(ScalingStrategy strategy);

    List<MetricsEntity> findTop100ByOrderByTimestampDesc();

    @Query("SELECT AVG(m.cpuUsage) FROM MetricsEntity m WHERE m.strategy = :strategy")
    Double findAverageCpuByStrategy(ScalingStrategy strategy);

    @Query("SELECT AVG(m.responseTime) FROM MetricsEntity m WHERE m.strategy = :strategy")
    Double findAverageResponseTimeByStrategy(ScalingStrategy strategy);

    void deleteByTimestampBefore(LocalDateTime timestamp);
}