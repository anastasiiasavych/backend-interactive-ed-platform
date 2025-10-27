package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.question.QuestionOptionDto;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface QuestionOptionMapper {
    default QuestionOptionDto map(String text) {
        if (text == null) {
            return null;
        }
        QuestionOptionDto dto = new QuestionOptionDto();
        dto.setText(text);
        return dto;
    }

    default String map(QuestionOptionDto option) {
        if (option == null) {
            return null;
        }
        return option.getText();
    }
}
