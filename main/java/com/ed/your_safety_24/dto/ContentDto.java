package com.ed.your_safety_24.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ContentDto {
    private Long id;
    
    @NotBlank(message = "Title is required")
    private String title;
    
    @NotBlank(message = "Content text is required")
    private String contentText;
    
    @NotNull(message = "Duration in minutes is required")
    private Integer durationMinutes;
    
    private Long moduleId;
}
