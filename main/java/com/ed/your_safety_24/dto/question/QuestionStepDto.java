package com.ed.your_safety_24.dto.question;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionStepDto {
    private Long id;
    private int stepNumber;
    private String description;
    private String situation;
    private int maxPoints;
    private List<QuestionActionDto> possibleActions;
    private List<QuestionOutcomeDto> possibleOutcomes;
    private List<QuestionMediaDto> media;
    private List<QuestionHintDto> hints;
    private String feedback;
    private String timeLimit;
    private String successCondition;
    private String failureCondition;
}
