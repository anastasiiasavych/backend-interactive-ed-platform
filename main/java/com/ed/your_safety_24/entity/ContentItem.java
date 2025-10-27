package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class ContentItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // TEXT, VIDEO, QUIZ, SIMULATION
    private String title;
    @Column(columnDefinition = "TEXT")
    private String content;
    private String mediaUrl;
    private Integer durationMinutes;
    private boolean isRequired;

    @Column(nullable = false)
    private Integer passingScore = 0;
    private Integer orderNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_id")
    private Lesson lesson;
}

