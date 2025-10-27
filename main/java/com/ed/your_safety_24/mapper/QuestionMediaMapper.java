package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.question.QuestionMediaDto;
import com.ed.your_safety_24.entity.QuestionMedia;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface QuestionMediaMapper {
    @Mapping(target = "type", source = "contentType")
    @Mapping(target = "url", source = "storagePath")
    @Mapping(target = "contentType", source = "contentType")

    QuestionMediaDto toDto(QuestionMedia questionMedia);

    List<QuestionMediaDto> toDtoList(List<QuestionMedia> questionMediaList);
}
