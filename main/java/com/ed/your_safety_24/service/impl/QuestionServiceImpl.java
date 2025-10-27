package com.ed.your_safety_24.service.impl;

import com.ed.your_safety_24.dto.question.QuestionDto;
import com.ed.your_safety_24.entity.Question;
import com.ed.your_safety_24.entity.Quiz;
import com.ed.your_safety_24.exception.ResourceNotFoundException;
import com.ed.your_safety_24.mapper.QuestionMapper;
import com.ed.your_safety_24.repository.QuestionRepository;
import com.ed.your_safety_24.repository.QuizRepository;
import com.ed.your_safety_24.service.question.QuestionService;
import com.ed.your_safety_24.service.common.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionServiceImpl extends BaseService<Question, Long> implements QuestionService {

    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;
    private final QuestionMapper questionMapper;

    public QuestionServiceImpl(QuestionRepository repository, QuizRepository quizRepository,
            QuestionMapper questionMapper) {
        super(repository);
        this.questionRepository = repository;
        this.quizRepository = quizRepository;
        this.questionMapper = questionMapper;
    }

    @Override
    protected String getEntityName() {
        return "Question";
    }

    @Override
    @Transactional
    public QuestionDto createQuestion(QuestionDto questionDto) {
        Question question = new Question();
        question.setText(questionDto.getText());
        question.setAnswerOptions(questionDto.getOptions() != null
                ? questionDto.getOptions().stream()
                        .map(opt -> opt.getText())
                        .collect(Collectors.toList())
                : List.of());

        if (questionDto.getQuizId() != null) {
            Quiz quiz = quizRepository.findById(questionDto.getQuizId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Quiz with id " + questionDto.getQuizId() + " not found"));
            question.setQuiz(quiz);
        }

        question.setPoints(questionDto.getPoints());
        question.setType(questionDto.getType() != null ? questionDto.getType().name() : "SINGLE_CHOICE");
        question.setExplanation(questionDto.getDescription());

        Question saved = questionRepository.save(question);
        return questionMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuestionDto> getAllQuestions() {
        return questionRepository.findAll()
                .stream()
                .map(questionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public QuestionDto getQuestionById(Long id) {
        Question question = findByIdOrThrow(id);
        return questionMapper.toDto(question);
    }

    @Override
    @Transactional
    public QuestionDto updateQuestion(Long id, QuestionDto questionDto) {
        Question question = findByIdOrThrow(id);

        if (questionDto.getText() != null) {
            question.setText(questionDto.getText());
        }
        if (questionDto.getOptions() != null) {
            question.setAnswerOptions(questionDto.getOptions().stream()
                    .map(opt -> opt.getText())
                    .collect(Collectors.toList()));
        }
        if (questionDto.getPoints() > 0) {
            question.setPoints(questionDto.getPoints());
        }
        if (questionDto.getType() != null) {
            question.setType(questionDto.getType().name());
        }
        if (questionDto.getDescription() != null) {
            question.setExplanation(questionDto.getDescription());
        }

        Question updated = questionRepository.save(question);
        return questionMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deleteQuestion(Long id) {
        existsOrThrow(id, "Question with id " + id + " not found");
        questionRepository.deleteById(id);
    }

    @Override
    @Transactional
    public List<QuestionDto> createQuestions(List<QuestionDto> questionDtos) {
        return questionDtos.stream()
                .map(this::createQuestion)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuestionDto> getQuestionsByType(String type) {
        return questionRepository.findByType(type)
                .stream()
                .map(questionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuestionDto> searchQuestions(String query) {
        // Simple search implementation
        return questionRepository.findByTextContaining(query)
                .stream()
                .map(questionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuestionDto> getQuestionsByTags(List<Long> tagIds) {
        // TODO: Implement tag filtering when tag entity is ready
        return getAllQuestions();
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuestionDto> getQuestionsByDifficulty(String difficulty) {
        // TODO: Implement difficulty filtering
        return getAllQuestions();
    }
}
