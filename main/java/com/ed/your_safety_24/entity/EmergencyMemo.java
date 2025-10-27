package com.ed.your_safety_24.entity;

import com.ed.your_safety_24.enums.SafetyGuideCategory;
import com.ed.your_safety_24.enums.SafetyGuideType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.HashSet;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "emergency_memos")
public class EmergencyMemo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private SafetyGuideCategory category;
    private SafetyGuideType type;
    private String courseName;
    private Long courseId;
    private LocalDateTime createdAt;
    @ManyToMany
    @JoinTable(name = "emergency_memo_related", joinColumns = @JoinColumn(name = "memo_id"), inverseJoinColumns = @JoinColumn(name = "related_memo_id"))
    private Set<EmergencyMemo> relatedMemos = new HashSet<>();
    private boolean isFavorited;
    private int viewsCount;
    private String lastViewedAt;
    private Integer requiredModuleOrder;
    private String priority;
}
