package com.ed.your_safety_24.dto;

import com.ed.your_safety_24.dto.course.CourseShortInfoDto;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserProgressDto {
    private Long id;
    private CourseShortInfoDto course;
    private Integer progressPercentage;
    private boolean completed;
    private LocalDateTime startDate;
    private LocalDateTime completionDate;
    private LocalDateTime lastAccessed;

    private Integer completedModules;
    private Integer totalModules;
    private Integer modulesProgress;
    private Integer completedLessons;
    private Integer totalLessons;

}
