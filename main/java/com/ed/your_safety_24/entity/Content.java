package com.ed.your_safety_24.entity;

import com.ed.your_safety_24.enums.ContentStatus;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

/**
 * Абстрактний базовий клас для всього навчального контенту.
 * Використовує стратегію успадкування SINGLE_TABLE, де всі типи контенту
 * зберігаються в одній таблиці з використанням дискримінатора content_type.
 */
@Entity
@Data
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "content_type")
public abstract class Content {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String contentText;

    @Column(nullable = false)
    private Integer passingScore = 0;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "module_id")
    private Module module;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ContentStatus status = ContentStatus.DRAFT;

    private String mediaUrl;
    private String thumbnailUrl;
    private Integer orderInModule;

    public Integer getPassingScore() {
        return passingScore;
    }

    public void setPassingScore(Integer passingScore) {
        this.passingScore = passingScore;
    }
}

