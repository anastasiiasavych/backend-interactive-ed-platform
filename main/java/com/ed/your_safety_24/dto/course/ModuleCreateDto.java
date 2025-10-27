package com.ed.your_safety_24.dto.course;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ModuleCreateDto {
    private String title;
    private String description;
    private String thumbnailUrl;
    private Integer orderNumber;
    private boolean isPublished;
    private List<ContentItemDto> contentItems;
}
