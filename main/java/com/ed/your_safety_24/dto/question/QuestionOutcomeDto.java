package com.ed.your_safety_24.dto.question;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOutcomeDto {
    private Long id;
    private String description;
    private String nextStepCondition;
    private int points;
    private String feedback;
    private List<String> consequences;
    private List<String> recommendations;
    private List<String> safetyMeasures;
    private String severityLevel;
    private String impactDescription;
}
