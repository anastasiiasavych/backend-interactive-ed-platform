package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Entity
@Table(name = "question_actions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionAction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private int points;
    private String feedback;
    private boolean positive;
    private String nextStepCondition;
    private String outcomeCondition;

    @ElementCollection
    @CollectionTable(name = "action_required_equipment", joinColumns = @JoinColumn(name = "action_id"))
    @Column(name = "equipment")
    private List<String> requiredEquipment;

    @ElementCollection
    @CollectionTable(name = "action_safety_precautions", joinColumns = @JoinColumn(name = "action_id"))
    @Column(name = "precaution")
    private List<String> safetyPrecautions;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_id")
    private QuestionStep step;
}
