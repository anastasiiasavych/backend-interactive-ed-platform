package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "question_simulations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionSimulation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String scenario;
    private String initialSituation;
    private String timeLimit;
    private String scoringSystem;
}
