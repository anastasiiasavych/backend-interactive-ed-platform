package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.Quiz;
import com.ed.your_safety_24.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {

    
    List<Quiz> findByModule(Module module);

    
    @Query("SELECT q FROM Quiz q WHERE q.module.id = :moduleId")
    List<Quiz> findByModuleId(@Param("moduleId") Long moduleId);


    
    @Query("SELECT DISTINCT q FROM Quiz q LEFT JOIN FETCH q.questions WHERE q.id = :quizId")
    Optional<Quiz> findByIdWithQuestions(@Param("quizId") Long quizId);

    
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END " +
            "FROM Quiz q JOIN q.progress p " +
            "WHERE q.id = :quizId AND p.user.id = :userId")
    boolean isQuizCompletedByUser(@Param("quizId") Long quizId,
                                  @Param("userId") Long userId);

    
    List<Quiz> findByCourseId(Long courseId);
}