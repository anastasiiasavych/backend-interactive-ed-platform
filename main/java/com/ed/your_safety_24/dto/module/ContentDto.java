package com.ed.your_safety_24.dto.module;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContentDto {
    private Long id;
    private String text;
    private String videoUrl;
    private String audioUrl;
    private String imageUrl;
}
