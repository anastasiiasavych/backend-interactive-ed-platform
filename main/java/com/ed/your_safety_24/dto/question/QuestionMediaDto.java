package com.ed.your_safety_24.dto.question;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionMediaDto {
    private String type; 
    private String url;
    private String description;
    private String altText;
    private String caption;
    private int width;
    private int height;

    private String contentType;
    private String thumbnailUrl;
    private String thumbnailCaption;
    private String thumbnailAltText;
}
