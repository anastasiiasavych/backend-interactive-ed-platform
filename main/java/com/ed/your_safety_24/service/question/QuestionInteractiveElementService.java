package com.ed.your_safety_24.service.question;

import com.ed.your_safety_24.dto.question.QuestionInteractiveElementDto;
import java.util.List;

/** Service for handling interactive element operations */
public interface QuestionInteractiveElementService {
    QuestionInteractiveElementDto createElement(QuestionInteractiveElementDto elementDto);

    List<QuestionInteractiveElementDto> createElements(List<QuestionInteractiveElementDto> elementDtos);

    List<QuestionInteractiveElementDto> getAllElements();

    QuestionInteractiveElementDto getElementById(Long id);

    List<QuestionInteractiveElementDto> getElementsByQuestion(Long questionId);

    List<QuestionInteractiveElementDto> getElementsByType(String type);

    List<QuestionInteractiveElementDto> searchElements(String query);

    QuestionInteractiveElementDto updateElement(Long id, QuestionInteractiveElementDto elementDto);

    void deleteElement(Long id);
}

