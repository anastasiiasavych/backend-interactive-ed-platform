package com.ed.your_safety_24.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProgressUpdateDto {
    private boolean completed;
    private Integer currentModule;
    private Integer currentLesson;
    private Integer score;
}
