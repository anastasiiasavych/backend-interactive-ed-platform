package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.Set;
import java.util.LinkedHashSet;

@Entity
@Table(name = "modules")
@Data
public class Module {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int durationMinutes; 
    private int orderInCourse;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @OneToMany(mappedBy = "module", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @OrderBy("orderInModule ASC")
    private Set<Content> contents = new LinkedHashSet<>();

    @OneToMany(mappedBy = "module", fetch = FetchType.LAZY)
    private List<Progress> userProgress;

    public boolean isCompletedForUser(Long userId) {
        if (userProgress == null)
            return false;
        return userProgress.stream()
                .anyMatch(progress -> progress.getUser().getId().equals(userId) && progress.isCompleted());
    }
}
