package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.aspectj.weaver.patterns.TypePatternQuestions;
import org.hibernate.validator.constraints.NotBlank;

import java.util.List;

@Getter
@Setter
@Entity
@Data
@DiscriminatorValue("QUIZ")
public class Quiz extends Content {
    // @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL) // Виправлено
    // CascadeType
    // private List<QuizQuestion> questions;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    private String description;

    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Question> questions;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @OneToMany(mappedBy = "quiz", fetch = FetchType.LAZY)
    private List<UserProgress> progress;

    @Column(name = "passing_score", nullable = false)
    private Integer passingScore = 0;

}
