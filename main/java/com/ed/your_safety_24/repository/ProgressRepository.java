package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.Progress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProgressRepository extends JpaRepository<Progress, Long> {
    @Query("SELECT COALESCE(AVG(CASE WHEN p.score IS NOT NULL THEN p.score ELSE 0 END), 0.0) FROM Progress p")
    Optional<Double> getAverageCompletionRate();

    List<Progress> findByUserId(Long userId);
    
    List<Progress> findByUserIdAndCompletedTrue(Long userId);
    
    Optional<Progress> findByUserIdAndCourse_Id(Long userId, Long courseId);

    @Query("SELECT COUNT(p) FROM Progress p WHERE p.user.id = :userId AND p.completed = true")
    Long countCompletedByUserId(@Param("userId") Long userId);

    @Query("SELECT COUNT(p) FROM Progress p WHERE p.user.id = :userId")
    Long countByUserId(@Param("userId") Long userId);
}
