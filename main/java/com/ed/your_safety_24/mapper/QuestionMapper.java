package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.question.QuestionDto;
import com.ed.your_safety_24.entity.Question;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = QuestionOptionMapper.class)
public interface QuestionMapper {
    @Mapping(target = "quizId", source = "quiz.id")
    @Mapping(target = "description", source = "explanation")
    @Mapping(target = "options", source = "answerOptions")
    QuestionDto toDto(Question question);

    @Mapping(target = "quiz", ignore = true)
    @Mapping(target = "explanation", source = "description")
    @Mapping(target = "answerOptions", source = "options")
    Question toEntity(QuestionDto questionDto);
}
