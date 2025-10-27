package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "question_steps")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionStep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int stepNumber;
    private String description;
    private String situation;
    private int maxPoints;
    private String feedback;
    private String timeLimit;
    private String successCondition;
    private String failureCondition;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "simulation_id")
    private QuestionSimulation simulation;
}
