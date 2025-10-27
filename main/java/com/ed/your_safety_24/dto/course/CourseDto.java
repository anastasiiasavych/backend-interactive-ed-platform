package com.ed.your_safety_24.dto.course;

import com.ed.your_safety_24.enums.ContentStatus;
import com.ed.your_safety_24.enums.CourseDifficulty;
import lombok.Data;

@Data
public class CourseDto {
    private Long id;
    private String title;
    private String description;
    private String thumbnailUrl;
    private CourseDifficulty difficulty;
    private boolean isCompleted;
    private ContentStatus status;
    
    public ContentStatus getStatus() {
        return status != null ? status : ContentStatus.DRAFT;
    }
    
    public void setStatus(ContentStatus status) {
        this.status = status;
    }
}