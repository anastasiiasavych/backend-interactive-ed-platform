package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "progress")
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "module_id", nullable = false)
    private Module module;

    private LocalDateTime lastAccessed;

    private boolean completed;

    @Column(name = "current_module")
    private Integer currentModule;

    @Column(name = "current_lesson")
    private Integer currentLesson;

    @ElementCollection
    @CollectionTable(
            name = "progress_modules",
            joinColumns = @JoinColumn(name = "progress_id")
    )
    @Column(name = "module_id")
    private List<Long> completedModules = new ArrayList<>();

    private Integer score;

    public void setUser(User user) {
        this.user = user;
    }

    public void setCourseId(Long courseId) {
        this.course.setId(courseId);
    }

    public List<Long> getCompletedModules() {
        return completedModules;
    }

    public void setCompletedModules(List<Long> completedModules) {
        this.completedModules = completedModules;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}
