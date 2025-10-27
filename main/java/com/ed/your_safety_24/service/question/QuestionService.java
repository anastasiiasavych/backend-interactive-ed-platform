package com.ed.your_safety_24.service.question;

import com.ed.your_safety_24.dto.question.QuestionDto;
import java.util.List;

public interface QuestionService {
    QuestionDto createQuestion(QuestionDto questionDto);

    List<QuestionDto> getAllQuestions();

    QuestionDto getQuestionById(Long id);

    QuestionDto updateQuestion(Long id, QuestionDto questionDto);

    void deleteQuestion(Long id);

    List<QuestionDto> createQuestions(List<QuestionDto> questionDtos);

    List<QuestionDto> getQuestionsByType(String type);

    List<QuestionDto> searchQuestions(String query);

    List<QuestionDto> getQuestionsByTags(List<Long> tagIds);

    List<QuestionDto> getQuestionsByDifficulty(String difficulty);
}

