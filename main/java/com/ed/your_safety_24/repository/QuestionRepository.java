package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByQuizId(Long quizId);

    List<Question> findByType(String type);

    List<Question> findByTextContaining(String query);
}
