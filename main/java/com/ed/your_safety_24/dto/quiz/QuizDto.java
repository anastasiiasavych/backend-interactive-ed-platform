package com.ed.your_safety_24.dto.quiz;

import com.ed.your_safety_24.dto.question.QuestionDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class QuizDto {
    private Long id;
    
    @NotBlank(message = "Title is required")
    private String title;
    
    @NotBlank(message = "Description is required")
    private String description;
    
    @NotEmpty(message = "Quiz must have at least one question")
    private List<QuestionDto> questions;
    
    private Long moduleId;
}
