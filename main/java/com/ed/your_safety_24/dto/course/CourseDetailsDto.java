package com.ed.your_safety_24.dto.course;


import com.ed.your_safety_24.dto.UserProgressDto;
import com.ed.your_safety_24.dto.emergency.EmergencyMemoDto;
import com.ed.your_safety_24.enums.CourseDifficulty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

import com.ed.your_safety_24.dto.emergency.EmergencyMemoDto;
import com.ed.your_safety_24.dto.module.ModuleDto;
import com.ed.your_safety_24.dto.UserProgressDto;
import com.ed.your_safety_24.enums.CourseDifficulty;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseDetailsDto {

    private Long id;
    private String title;
    private String description;
    private String thumbnailUrl;

    private String videoPreviewUrl;
    private CourseDifficulty difficulty;
    private Integer totalDurationHours;
    private Integer totalModules;
    private Integer totalLessons;
    private Double averageRating;
    private Boolean isEnrolled;

    private List<EmergencyMemoDto> safetyMemos;
    private List<ModuleDto> modules;
    private UserProgressDto userProgress;

}
