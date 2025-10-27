package com.ed.your_safety_24.dto.course;

import com.ed.your_safety_24.enums.CourseDifficulty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CourseRequest {
    @NotBlank
    private String title;
    
    @NotBlank
    private String description;
    
    @NotNull
    private CourseDifficulty difficulty;
    
    private String imageUrl;
}
