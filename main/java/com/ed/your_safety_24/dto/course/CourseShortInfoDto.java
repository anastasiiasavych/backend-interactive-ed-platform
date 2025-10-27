package com.ed.your_safety_24.dto.course;

import com.ed.your_safety_24.enums.ContentStatus;
import com.ed.your_safety_24.enums.CourseDifficulty;
import lombok.Data;

@Data
public class CourseShortInfoDto {
    private Long id;
    private String title;
    private String shortDescription;
    private String thumbnailUrl;
    private CourseDifficulty difficulty;
    private Integer durationHours;
    private Integer modulesCount;
    private ContentStatus status;
    private boolean published;
    private String category;

    private Double averageRating;
    private boolean isEnrolled;
    private Double userProgress;
}
