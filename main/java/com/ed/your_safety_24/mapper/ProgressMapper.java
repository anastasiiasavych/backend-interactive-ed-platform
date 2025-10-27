package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.ProgressDto;
import com.ed.your_safety_24.entity.Progress;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProgressMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "courseId", source = "course.id")
    ProgressDto toDto(Progress progress);
}
