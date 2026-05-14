package org.example.autoscalingplatform.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.autoscalingplatform.model.enums.ScalingStrategy;

import java.time.LocalDateTime;

@Entity
@Table(name = "scaling_events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScalingEventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String action;

    @Column(nullable = false)
    private Integer previousInstances;

    @Column(nullable = false)
    private Integer newInstances;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private ScalingStrategy strategy;

    @Column(nullable = false, length = 500)
    private String reason;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @PrePersist
    protected void onCreate() {
        if (timestamp == null) {
            timestamp = LocalDateTime.now();
        }
    }
}