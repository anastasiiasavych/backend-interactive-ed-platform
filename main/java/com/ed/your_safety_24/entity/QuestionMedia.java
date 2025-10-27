package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class QuestionMedia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long questionId;
    private String filename;
    private String contentType;
    private Long size;
    private String storagePath;
    private Date uploadDate;

    private String type;
    private String url;
    private String description;
    private String altText;
    private String caption;
    private Integer width;
    private Integer height;
    private String thumbnailUrl;
    private String thumbnailCaption;
    private String thumbnailAltText;
}
