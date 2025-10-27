package com.ed.your_safety_24.service.impl;

import com.ed.your_safety_24.dto.question.QuestionTagDto;
import com.ed.your_safety_24.entity.QuestionTag;
import com.ed.your_safety_24.repository.QuestionTagRepository;
import com.ed.your_safety_24.service.question.QuestionTagService;
import com.ed.your_safety_24.service.common.BaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionTagServiceImpl extends BaseService<QuestionTag, Long> implements QuestionTagService {

    private final QuestionTagRepository questionTagRepository;

    @Autowired
    public QuestionTagServiceImpl(QuestionTagRepository questionTagRepository) {
        super(questionTagRepository);
        this.questionTagRepository = questionTagRepository;
    }

    @Override
    protected String getEntityName() {
        return "QuestionTag";
    }

    @Override
    public QuestionTagDto createTag(QuestionTagDto tagDto) {
        QuestionTag tag = convertToEntity(tagDto);
        QuestionTag savedTag = questionTagRepository.save(tag);
        return convertToDto(savedTag);
    }

    @Override
    public List<QuestionTagDto> createTags(List<QuestionTagDto> tagDtos) {
        List<QuestionTag> tags = tagDtos.stream()
                .map(this::convertToEntity)
                .collect(Collectors.toList());
        List<QuestionTag> savedTags = questionTagRepository.saveAll(tags);
        return savedTags.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionTagDto> getAllTags() {
        List<QuestionTag> tags = questionTagRepository.findAll();
        return tags.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionTagDto getTagById(Long id) {
        QuestionTag tag = findByIdOrThrow(id);
        return convertToDto(tag);
    }

    @Override
    public QuestionTagDto updateTag(Long id, QuestionTagDto tagDto) {
        existsOrThrow(id, "QuestionTag with id " + id + " not found");
        QuestionTag updatedTag = convertToEntity(tagDto);
        updatedTag.setId(id);
        return convertToDto(questionTagRepository.save(updatedTag));
    }

    @Override
    public void deleteTag(Long id) {
        existsOrThrow(id, "QuestionTag with id " + id + " not found");
        questionTagRepository.deleteById(id);
    }

    @Override
    public List<String> getAllCategories() {
        return questionTagRepository.findAllCategories();
    }

    @Override
    public List<QuestionTagDto> getTagsByCategory(String category) {
        List<QuestionTag> tags = questionTagRepository.findByCategory(category);
        return tags.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionTagDto> searchTags(String query) {
        List<QuestionTag> tags = questionTagRepository.searchTags(query);
        return tags.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private QuestionTag convertToEntity(QuestionTagDto dto) {
        QuestionTag tag = new QuestionTag();
        tag.setName(dto.getName());
        tag.setCategory(dto.getCategory());
        tag.setDescription(dto.getDescription());
        tag.setRequired(dto.isRequired());
        tag.setPriority(dto.getPriority());
        tag.setParentTag(dto.getParentTag());
        return tag;
    }

    private QuestionTagDto convertToDto(QuestionTag tag) {
        QuestionTagDto dto = new QuestionTagDto();
        dto.setId(tag.getId());
        dto.setName(tag.getName());
        dto.setCategory(tag.getCategory());
        dto.setDescription(tag.getDescription());
        dto.setRequired(tag.isRequired());
        dto.setPriority(tag.getPriority());
        dto.setParentTag(tag.getParentTag());
        return dto;
    }
}
