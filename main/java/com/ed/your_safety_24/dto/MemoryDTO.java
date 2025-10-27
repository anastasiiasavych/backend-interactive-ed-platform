package com.ed.your_safety_24.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MemoryDTO {
    private Long id;
    private String title;
    private String content;
    private Long courseId;
    private String courseTitle;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
