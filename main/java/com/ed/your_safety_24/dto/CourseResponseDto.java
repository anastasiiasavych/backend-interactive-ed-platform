package com.ed.your_safety_24.dto;

import com.ed.your_safety_24.enums.CourseDifficulty;
import lombok.Data;

@Data
public class CourseResponseDto {
    private Long id;
    private String title;
    private String description;
    private String thumbnailUrl;
    private CourseDifficulty difficulty;
    private boolean isPublished;
    private boolean isCompleted;
    private Integer numberOfModules;
    private Integer numberOfQuizzes;
}
