package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class UserProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

    private Integer completedModules = 0;
    private Integer completedLessons = 0;
    private Integer correctAnswers = 0;
    private Integer totalQuestions = 0;

    private LocalDateTime startDate;
    private LocalDateTime lastAccessedDate;
    private LocalDateTime completedDate;
}
