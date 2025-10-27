package com.ed.your_safety_24.dto.question;

import com.ed.your_safety_24.enums.QuestionType;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDto {
    private Long id;
    private Long quizId;
    private QuestionType type;
    private String title;
    private String description;
    private String text;
    private int points;
    private boolean isRequired;
    private boolean isTimed;
    private int timeLimitSeconds;
    private String feedback;
    private List<QuestionOptionDto> options;
    private List<QuestionMediaDto> media;
    private List<QuestionHintDto> hints;
    private List<QuestionTagDto> tags;
    private List<QuestionDifficultyDto> difficulties;
}
