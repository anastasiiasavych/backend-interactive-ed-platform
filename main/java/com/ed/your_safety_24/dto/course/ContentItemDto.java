package com.ed.your_safety_24.dto.course;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;
import com.ed.your_safety_24.dto.question.QuestionDto;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContentItemDto {
    private String type; 
    private String title;
    private String content;
    private String mediaUrl;
    private Integer durationMinutes;
    private boolean isRequired;
    private Integer passingScore = 0; 
    private Integer orderNumber;
    private List<QuestionDto> questions;
}
