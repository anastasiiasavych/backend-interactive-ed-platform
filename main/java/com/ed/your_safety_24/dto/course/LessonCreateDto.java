package com.ed.your_safety_24.dto.course;

import java.util.List;

import lombok.Data;

@Data
public class LessonCreateDto {
    private String title;
    private String description;
    private String type;
    private List<ContentItemDto> content;
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public List<ContentItemDto> getContent() { return content; }
    public void setContent(List<ContentItemDto> content) { this.content = content; }
}
