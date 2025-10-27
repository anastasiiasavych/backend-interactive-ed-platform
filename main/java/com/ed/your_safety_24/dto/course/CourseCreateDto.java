package com.ed.your_safety_24.dto.course;

import com.ed.your_safety_24.enums.ContentStatus;
import com.ed.your_safety_24.enums.CourseDifficulty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseCreateDto {
    private Long id; 
    private String title;
    private String description;
    private String thumbnailUrl;

    private CourseDifficulty difficulty;
    private Integer durationMinutes;
    private String language;
    private String category;
    private boolean published;
    private ContentStatus status;

    public boolean isPublished() {
        return published;
    }
    
    public void setPublished(boolean published) {
        this.published = published;
    }
    
    public ContentStatus getStatus() {
        return status != null ? status : ContentStatus.DRAFT;
    }
    
    public void setStatus(ContentStatus status) {
        this.status = status;
    }
    private String prerequisites;
    private String learningOutcomes;
    private String targetAudience;
    private List<ModuleCreateDto> modules;
    private List<String> tags;
    private List<String> relatedCourses;
    private List<String> recommendedReading;
    private List<String> additionalResources;
}
