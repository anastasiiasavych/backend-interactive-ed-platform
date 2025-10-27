package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.question.QuestionInteractiveElementDto;
import com.ed.your_safety_24.entity.QuestionInteractiveElement;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface QuestionInteractiveElementMapper {
    QuestionInteractiveElement toEntity(QuestionInteractiveElementDto dto);
    QuestionInteractiveElementDto toDto(QuestionInteractiveElement entity);
    void updateEntityFromDto(QuestionInteractiveElementDto dto, @MappingTarget QuestionInteractiveElement entity);
}
