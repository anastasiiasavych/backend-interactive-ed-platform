package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.emergency.EmergencyMemoDto;
import com.ed.your_safety_24.entity.EmergencyMemo;
import org.mapstruct.Mapper;
import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface EmergencyMemoMapper {

    EmergencyMemoDto toDto(EmergencyMemo entity);

    List<EmergencyMemoDto> toDtoList(Set<EmergencyMemo> entities);
}
