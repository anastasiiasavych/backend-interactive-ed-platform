package com.ed.your_safety_24.dto;

import lombok.Data;
import java.time.LocalDateTime;
@Data
public class UserCourseProgressDto {

    private Integer progressPercentage;
    private Integer completedModules;
    private Integer totalModules;
    private Integer completedLessons;
    private Integer totalLessons;
    private LocalDateTime startDate;
    private LocalDateTime lastAccessedDate;
    private LocalDateTime completedDate;
    private Boolean isCompleted;



}
