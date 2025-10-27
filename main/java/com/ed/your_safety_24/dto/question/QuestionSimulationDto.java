package com.ed.your_safety_24.dto.question;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionSimulationDto {
    private String scenario;
    private String initialSituation;
    private List<QuestionStepDto> steps;
    private List<QuestionActionDto> possibleActions;
    private List<QuestionOutcomeDto> outcomes;
    private Map<String, String> variables;
    private Map<String, String> conditions;
    private String successCondition;
    private String failureCondition;
    private List<String> requiredEquipment;
    private List<String> safetyPrecautions;
    private String timeLimit;
    private String scoringSystem;
    private List<QuestionFeedbackDto> feedback;
}
