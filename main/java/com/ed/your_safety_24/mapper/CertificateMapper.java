package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.CertificateDto;
import com.ed.your_safety_24.entity.Certificate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CertificateMapper {

    @Mapping(target = "userName", expression = "java(certificate.getUser().getFullName())")
    @Mapping(target = "courseTitle", source = "course.title")
    @Mapping(target = "pdfContent", ignore = true)
    CertificateDto toDto(Certificate certificate);

    default List<CertificateDto> toDtoList(List<Certificate> certificates) {
        if (certificates == null) {
            return null;
        }
        return certificates.stream()
                .map(this::toDto)
                .toList();
    }
}
