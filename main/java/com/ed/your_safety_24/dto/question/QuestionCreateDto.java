package com.ed.your_safety_24.dto.question;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionCreateDto {
    private String text;
    private List<String> answerOptions;
    private Long correctAnswerId;
    private int points;
    private String type; 
    private String explanation; 
}
