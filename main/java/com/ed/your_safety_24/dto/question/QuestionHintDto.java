package com.ed.your_safety_24.dto.question;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionHintDto {
    private String text;
    private String type; 
    private String mediaUrl;
    private String mediaAltText;
    private String mediaDescription;
    private int pointsCost;
    private String unlockCondition;
    private String hintGroup;
    private int hintOrder;
}
