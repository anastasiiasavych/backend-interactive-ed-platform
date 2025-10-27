package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.quiz.QuizDto;
import com.ed.your_safety_24.dto.quiz.QuizRequest;
import com.ed.your_safety_24.entity.Quiz;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = QuestionMapper.class)
public interface QuizMapper {

    @Mapping(target = "moduleId", source = "module.id")
    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "questions", source = "questions")
    QuizDto toDto(Quiz quiz);

    @Mapping(target = "course", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "title", source = "title")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "questions", source = "questions")
    Quiz toEntity(QuizRequest request);
}
