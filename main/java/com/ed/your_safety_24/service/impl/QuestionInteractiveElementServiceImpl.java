package com.ed.your_safety_24.service.impl;

import com.ed.your_safety_24.dto.question.QuestionInteractiveElementDto;
import com.ed.your_safety_24.entity.QuestionInteractiveElement;
import com.ed.your_safety_24.mapper.QuestionInteractiveElementMapper;
import com.ed.your_safety_24.repository.QuestionInteractiveElementRepository;
import com.ed.your_safety_24.service.question.QuestionInteractiveElementService;
import com.ed.your_safety_24.service.common.BaseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionInteractiveElementServiceImpl extends BaseService<QuestionInteractiveElement, Long>
        implements QuestionInteractiveElementService {
    private final QuestionInteractiveElementRepository repository;
    private final QuestionInteractiveElementMapper mapper;

    public QuestionInteractiveElementServiceImpl(QuestionInteractiveElementRepository repository,
            QuestionInteractiveElementMapper mapper) {
        super(repository);
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    protected String getEntityName() {
        return "QuestionInteractiveElement";
    }

    @Override
    public QuestionInteractiveElementDto createElement(QuestionInteractiveElementDto elementDto) {
        QuestionInteractiveElement entity = mapper.toEntity(elementDto);
        entity = repository.save(entity);
        return mapper.toDto(entity);
    }

    @Override
    public List<QuestionInteractiveElementDto> createElements(List<QuestionInteractiveElementDto> elementDtos) {
        return elementDtos.stream()
                .map(this::createElement)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionInteractiveElementDto> getAllElements() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionInteractiveElementDto getElementById(Long id) {
        QuestionInteractiveElement entity = findByIdOrThrow(id);
        return mapper.toDto(entity);
    }

    @Override
    public List<QuestionInteractiveElementDto> getElementsByQuestion(Long questionId) {
        return repository.findByQuestionId(questionId).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionInteractiveElementDto> getElementsByType(String type) {
        return repository.findByType(type).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionInteractiveElementDto> searchElements(String query) {
        return repository.findByDescriptionContainingIgnoreCase(query).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionInteractiveElementDto updateElement(Long id, QuestionInteractiveElementDto elementDto) {
        QuestionInteractiveElement entity = findByIdOrThrow(id);
        mapper.updateEntityFromDto(elementDto, entity);
        entity = repository.save(entity);
        return mapper.toDto(entity);
    }

    @Override
    public void deleteElement(Long id) {
        repository.deleteById(id);
    }
}
