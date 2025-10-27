package com.ed.your_safety_24.dto.image;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImageUploadDto {
    private String filename;
    private String contentType;
    private Long size;
    private String description;
    private String type; 
    private Long entityId; 
}
