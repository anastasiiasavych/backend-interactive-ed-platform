package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.UserProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserProgressRepository extends JpaRepository<UserProgress, Long> {
    Optional<UserProgress> findByUserIdAndCourseId(Long userId, Long courseId);
    Optional<UserProgress> findByUserId(Long userId);
}
