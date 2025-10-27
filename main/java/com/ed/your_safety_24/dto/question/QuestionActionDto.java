package com.ed.your_safety_24.dto.question;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionActionDto {
    private Long id;
    private String description;
    private int points;
    private String feedback;
    private boolean isPositive;
    private List<String> requiredEquipment;
    private List<String> safetyPrecautions;
    private List<String> consequences;
    private String nextStepCondition;
    private String outcomeCondition;
}
