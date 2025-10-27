package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@DiscriminatorValue("LESSON")
public class Lesson extends Content {
    @Override
    public Integer getPassingScore() {
        return super.getPassingScore();
    }

    @Override
    public void setPassingScore(Integer passingScore) {
        super.setPassingScore(passingScore);
    }

    @OneToMany(mappedBy = "lesson", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private java.util.List<ContentItem> contentItems = new java.util.ArrayList<>();
}