package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.QuestionTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Set;

public interface QuestionTagRepository extends JpaRepository<QuestionTag, Long> {
    
    @Query("SELECT DISTINCT t.category FROM QuestionTag t")
    List<String> findAllCategories();

    List<QuestionTag> findByCategory(String category);

    @Query("SELECT t FROM QuestionTag t WHERE LOWER(t.name) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(t.description) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(t.category) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<QuestionTag> searchTags(@Param("query") String query);

    @Query("SELECT t FROM QuestionTag t WHERE t.parentTag = :parentTag")
    List<QuestionTag> findByParentTag(@Param("parentTag") String parentTag);

    @Query("SELECT t FROM QuestionTag t WHERE t.id IN :tagIds")
    List<QuestionTag> findByIds(@Param("tagIds") Set<Long> tagIds);
}
