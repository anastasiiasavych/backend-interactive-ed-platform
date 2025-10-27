package com.ed.your_safety_24.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ed.your_safety_24.entity.EmergencyMemo;
import com.ed.your_safety_24.enums.SafetyGuideCategory;
import java.util.List;

public interface EmergencyMemoRepository extends JpaRepository<EmergencyMemo, Long> {
    List<EmergencyMemo> findByCategory(SafetyGuideCategory category);

    List<EmergencyMemo> findByPriorityIgnoreCase(String priority);

    List<EmergencyMemo> findByRelatedMemos_Id(Long memoId);

    List<EmergencyMemo> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title,
            String description);
}