package com.ed.your_safety_24.dto.question;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionFeedbackDto {
    private String feedbackText;
    private String feedbackType;  
    private String feedbackCategory;  
    private boolean isImportant;
    private String additionalInfo;
}
