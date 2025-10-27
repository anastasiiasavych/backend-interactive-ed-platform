package com.ed.your_safety_24.dto.quiz;

import com.ed.your_safety_24.dto.question.QuestionDto;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class QuizRequest {
    @NotEmpty
    private String title;

    @NotEmpty
    private String description;

    @NotNull
    private Long moduleId;

    private List<QuestionDto> questions;
}
