package com.ed.your_safety_24.entity;

import com.ed.your_safety_24.enums.ContentStatus;
import com.ed.your_safety_24.enums.CourseDifficulty;
import com.ed.your_safety_24.entity.EmergencyMemo;
import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "courses")
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(mappedBy = "enrolledCourses", fetch = FetchType.LAZY)
    private Set<User> enrolledUsers = new HashSet<>();

    @Column(nullable = false)
    private String title;

    private String description;
    private String thumbnailUrl;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @OrderBy("orderInCourse ASC")
    private List<Module> modules;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Memory> memories = new java.util.ArrayList<>();

    @Enumerated(EnumType.STRING)
    private CourseDifficulty difficulty;

    @Column(name = "is_published")
    private boolean isPublished = false;

    public boolean isPublished() {
        return isPublished;
    }

    public void setPublished(boolean published) {
        this.isPublished = published;
    }

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "course_memos", joinColumns = @JoinColumn(name = "course_id"), inverseJoinColumns = @JoinColumn(name = "memo_id"))
    private Set<EmergencyMemo> safetyMemos = new HashSet<>();

    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY)
    private List<UserProgress> progress;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ContentStatus status = ContentStatus.DRAFT;

    private String category;

    private Double averageRating;

    public int calculateDurationInHours() {
        if (modules == null || modules.isEmpty()) {
            return 0;
        }
        int totalMinutes = modules.stream()
                .filter(module -> module.getContents() != null)
                .flatMap(module -> module.getContents().stream())
                .mapToInt(content -> content.getDurationMinutes() != null ? content.getDurationMinutes() : 0)
                .sum();
        return (int) Math.ceil(totalMinutes / 60.0);
    }
}
