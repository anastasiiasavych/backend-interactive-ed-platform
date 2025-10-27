package com.ed.your_safety_24.service.question;

import com.ed.your_safety_24.dto.question.QuestionTagDto;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface QuestionTagService {
    QuestionTagDto createTag(QuestionTagDto tagDto);

    List<QuestionTagDto> createTags(List<QuestionTagDto> tagDtos);

    List<QuestionTagDto> getAllTags();

    QuestionTagDto getTagById(Long id);

    QuestionTagDto updateTag(Long id, QuestionTagDto tagDto);

    void deleteTag(Long id);

    List<String> getAllCategories();

    List<QuestionTagDto> getTagsByCategory(String category);

    List<QuestionTagDto> searchTags(String query);
}

