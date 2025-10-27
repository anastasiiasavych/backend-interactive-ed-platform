package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.QuestionMedia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionMediaRepository extends JpaRepository<QuestionMedia, Long> {
    List<QuestionMedia> findByQuestionId(Long questionId);
    List<QuestionMedia> findByContentTypeContaining(String type);
}
