package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.ContentDto;
import com.ed.your_safety_24.entity.Content;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ContentMapper {
    @Mapping(target = "moduleId", source = "module.id")
    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "contentText", source = "contentText")
    @Mapping(target = "durationMinutes", source = "durationMinutes")
    ContentDto toDto(Content content);
}
