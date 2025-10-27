package com.ed.your_safety_24.dto.module;

import lombok.Data;
import com.ed.your_safety_24.dto.module.ContentDto;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ModuleDto {

    private Long id;
    private String title;
    private ContentDto content;
    private String description;
    private Integer orderInCourse;
    private Integer durationMinutes;
    private String thumbnailUrl;

    private Integer completedLessons;
    private Integer totalLessons;
    private Double progressPercentage;
    private boolean locked;

    private List<ContentDto> contents;
}
