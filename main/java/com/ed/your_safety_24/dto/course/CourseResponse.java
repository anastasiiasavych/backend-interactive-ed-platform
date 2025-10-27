package com.ed.your_safety_24.dto.course;

import com.ed.your_safety_24.dto.module.ModuleDto;
import lombok.Data;
import java.util.List;

@Data
public class CourseResponse {
    private Long id;
    private String title;
    private String description;
    private List<ModuleDto> modules;
    private String category; 
    private String difficulty;
    private Integer durationMinutes;
    private Boolean published;
}
