package com.ed.your_safety_24.service.quiz;

import com.ed.your_safety_24.dto.quiz.QuizDto;
import com.ed.your_safety_24.dto.quiz.QuizResultDto;
import com.ed.your_safety_24.dto.quiz.UserAnswersDto;
import com.ed.your_safety_24.dto.question.QuestionCreateDto;
import com.ed.your_safety_24.dto.question.QuestionDto;
import com.ed.your_safety_24.entity.Quiz;
import com.ed.your_safety_24.entity.Question;
import com.ed.your_safety_24.exception.ResourceNotFoundException;
import com.ed.your_safety_24.mapper.QuizMapper;
import com.ed.your_safety_24.mapper.QuestionMapper;
import com.ed.your_safety_24.repository.QuizRepository;
import com.ed.your_safety_24.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuizService {
    private final QuizRepository quizRepository;
    private final QuizMapper quizMapper;
    private final QuestionRepository questionRepository;
    private final QuestionMapper questionMapper;

    public QuizResultDto submitQuiz(Long quizId, List<Long> selectedAnswers) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));

        Map<Long, Long> answersMap = quiz.getQuestions().stream()
                .collect(Collectors.toMap(
                        Question::getId,
                        q -> selectedAnswers.get(quiz.getQuestions().indexOf(q))));

        int score = calculateScore(quiz, new UserAnswersDto(answersMap));
        return QuizResultDto.builder()
                .score(score)
                .isPassed(score >= quiz.getPassingScore())
                .build();
    }

    public List<QuizDto> getAllQuizzes() {
        return quizRepository.findAll().stream()
                .map(quizMapper::toDto)
                .collect(Collectors.toList());
    }

    public QuizDto getQuizById(Long id) {
        return quizRepository.findById(id)
                .map(quizMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));
    }

    public List<QuizDto> getQuizzesByCourse(Long courseId) {
        return quizRepository.findByCourseId(courseId).stream()
                .map(quizMapper::toDto)
                .collect(Collectors.toList());
    }

    public QuestionDto createQuestion(Long quizId, QuestionCreateDto dto) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));
        Question question = new Question();
        question.setText(dto.getText());
        question.setAnswerOptions(dto.getAnswerOptions());
        question.setCorrectAnswerId(dto.getCorrectAnswerId());
        question.setPoints(dto.getPoints());
        question.setType(dto.getType());
        question.setExplanation(dto.getExplanation());
        question.setQuiz(quiz);
        Question saved = questionRepository.save(question);
        return questionMapper.toDto(saved);
    }

    public List<QuestionDto> getQuestions(Long quizId) {
        List<Question> list = questionRepository.findByQuizId(quizId);
        return list.stream().map(questionMapper::toDto).collect(Collectors.toList());
    }

    private int calculateScore(Quiz quiz, UserAnswersDto answers) {
        return quiz.getQuestions().stream()
                .mapToInt(question -> {
                    Long correctAnswerId = question.getCorrectAnswerId();
                    Long userAnswerId = answers.questionToAnswerMap().get(question.getId());
                    return correctAnswerId.equals(userAnswerId) ? question.getPoints() : 0;
                })
                .sum();
    }
}

