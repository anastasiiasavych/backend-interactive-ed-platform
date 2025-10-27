package com.ed.your_safety_24.dto.quiz;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuizResultDto {
    private int score;
    private boolean isPassed;
    private String feedback; 
}