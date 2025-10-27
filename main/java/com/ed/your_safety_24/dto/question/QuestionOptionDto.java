package com.ed.your_safety_24.dto.question;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOptionDto {
    private String text;
    private boolean isCorrect;
    private String feedback;
    private int points;
    private String explanation;
    private String type; 
    private String mediaUrl;
    private String mediaAltText;
    private String mediaDescription;
}
