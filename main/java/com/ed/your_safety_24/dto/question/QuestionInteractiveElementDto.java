package com.ed.your_safety_24.dto.question;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionInteractiveElementDto {
    private String type; 
    private String description;
    private List<String> targets;
    private List<String> sources;
    private List<String> correctPairs;
    private List<String> hotSpots;
    private List<String> sequence;
    private Map<String, String> feedback;
    private int pointsPerCorrect;
    private int pointsPerIncorrect;
    private boolean isCaseSensitive;
    private boolean isPartialCredit;
    private String validationRegex;
    private String validationMessage;
}
