package com.medirec.medirec.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "health_surveys")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthSurvey {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many surveys can belong to one user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(length = 10)
    private String bloodGroup;

    @Column(length = 255)
    private String allergies;

    private boolean hasDiabetes;
    private boolean hasHeartCondition;
    private boolean hasAsthma;
    private boolean hasHypertension;

    @Column(length = 255)
    private String otherConditions;
}
