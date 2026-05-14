package org.example.autoscalingplatform.dao;

import org.example.autoscalingplatform.model.entity.ScalingEventEntity;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ScalingEventRepository extends JpaRepository<ScalingEventEntity, Long> {

    List<ScalingEventEntity> findTop50ByOrderByTimestampDesc();

    List<ScalingEventEntity> findByStrategy(ScalingStrategy strategy);

    List<ScalingEventEntity> findByTimestampBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT COUNT(e) FROM ScalingEventEntity e WHERE e.strategy = :strategy AND e.action LIKE 'SCALE%'")
    Long countScalingActionsByStrategy(ScalingStrategy strategy);
}