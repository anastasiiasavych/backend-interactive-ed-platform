package com.ed.your_safety_24.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "questions")
@Data
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String text;

    @ElementCollection 
    private List<String> answerOptions;

    @Column(name = "correct_answer_id", nullable = false)
    private Long correctAnswerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;

    @Column(name = "points", nullable = false)
    private int points;

    @Column(name = "type", nullable = false)
    private String type;

    @Column(name = "explanation")
    private String explanation;

}
