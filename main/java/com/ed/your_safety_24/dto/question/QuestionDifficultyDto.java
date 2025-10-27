package com.ed.your_safety_24.dto.question;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDifficultyDto {
    private String level; 
    private String description;
    private int pointsMultiplier;
    private int timeMultiplier;
    private String icon;
    private String color;
    private int requiredExperience;
    private String prerequisites;
}
