package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.Course;
import com.ed.your_safety_24.enums.CourseDifficulty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long>{

    
    Page<Course> findByIsPublishedIsTrue(Pageable pageable);

    
    @Query("SELECT DISTINCT c FROM Course c " +
            "LEFT JOIN FETCH c.modules m " +
            "LEFT JOIN FETCH m.contents " +
            "WHERE c.id = :id")
    Optional<Course> findByIdWithModulesAndContents(@Param("id") Long id);

    
    @Query("SELECT c FROM Course c " +
            "LEFT JOIN FETCH c.progress p " +
            "WHERE p.user.id = :userId")
    List<Course> findCoursesWithUserProgress(@Param("userId") Long userId);


    
    List<Course> findByDifficultyAndIsPublishedIsTrue(CourseDifficulty difficulty);

    
    @Query("SELECT c FROM Course c WHERE " +
            "c.isPublished = true AND " +
            "(LOWER(c.title) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(c.description) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<Course> searchPublishedCourses(@Param("query") String query);


    
    
    List<Course> findByStatus(com.ed.your_safety_24.enums.ContentStatus status);
    
    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END " +
            "FROM Course c JOIN c.enrolledUsers e " +
            "WHERE c.id = :courseId AND e.id = :userId")
    boolean isUserEnrolled(@Param("courseId") Long courseId,
                           @Param("userId") Long userId);

    
    @Query("SELECT COALESCE(AVG(CASE WHEN p.score IS NOT NULL THEN p.score ELSE 0 END), 0.0) FROM Progress p")
    Double calculateAverageCompletionRate();
}

