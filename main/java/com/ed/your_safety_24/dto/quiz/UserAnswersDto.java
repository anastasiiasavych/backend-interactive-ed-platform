package com.ed.your_safety_24.dto.quiz;

import java.util.Map;

public record UserAnswersDto(
        Map<Long, Long> questionToAnswerMap
) {
    public UserAnswersDto {
        if (questionToAnswerMap == null) {
            throw new IllegalArgumentException("Answer map cannot be null");
        }
    }
}