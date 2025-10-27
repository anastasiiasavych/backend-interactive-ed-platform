package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Entity
@Table(name = "question_outcomes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOutcome {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private String nextStepCondition;
    private int points;
    private String feedback;
    private String severityLevel;
    private String impactDescription;

    @ElementCollection
    @CollectionTable(name = "outcome_consequences", joinColumns = @JoinColumn(name = "outcome_id"))
    @Column(name = "consequence")
    private List<String> consequences;

    @ElementCollection
    @CollectionTable(name = "outcome_recommendations", joinColumns = @JoinColumn(name = "outcome_id"))
    @Column(name = "recommendation")
    private List<String> recommendations;

    @ElementCollection
    @CollectionTable(name = "outcome_safety_measures", joinColumns = @JoinColumn(name = "outcome_id"))
    @Column(name = "safety_measure")
    private List<String> safetyMeasures;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "action_id")
    private QuestionAction action;
}
