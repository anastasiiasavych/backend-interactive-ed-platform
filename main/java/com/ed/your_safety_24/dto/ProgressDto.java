package com.ed.your_safety_24.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProgressDto {
    private Long id;
    private Long userId;
    private Long courseId;
    private List<Long> completedModules;
    private Integer score;
}
