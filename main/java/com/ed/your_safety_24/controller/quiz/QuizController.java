package com.ed.your_safety_24.controller.quiz;

import com.ed.your_safety_24.dto.quiz.QuizDto;
import com.ed.your_safety_24.dto.quiz.QuizResultDto;
import com.ed.your_safety_24.dto.question.QuestionCreateDto;
import com.ed.your_safety_24.dto.question.QuestionDto;
import com.ed.your_safety_24.service.quiz.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @GetMapping
    public ResponseEntity<List<QuizDto>> getAllQuizzes() {
        return ResponseEntity.ok(quizService.getAllQuizzes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuizDto> getQuizById(@PathVariable Long id) {
        return ResponseEntity.ok(quizService.getQuizById(id));
    }

    @PostMapping("/{id}/submit")
    public ResponseEntity<QuizResultDto> submitQuiz(@PathVariable Long id, @RequestBody List<Long> selectedAnswers) {
        return ResponseEntity.ok(quizService.submitQuiz(id, selectedAnswers));
    }

    @GetMapping("/by-course/{courseId}")
    public ResponseEntity<List<QuizDto>> getQuizzesByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(quizService.getQuizzesByCourse(courseId));
    }

    @PostMapping("/{quizId}/questions")
    public ResponseEntity<QuestionDto> createQuestion(@PathVariable Long quizId,
            @RequestBody QuestionCreateDto questionDto) {
        QuestionDto created = quizService.createQuestion(quizId, questionDto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{quizId}/questions")
    public ResponseEntity<List<QuestionDto>> getQuestions(@PathVariable Long quizId) {
        List<QuestionDto> list = quizService.getQuestions(quizId);
        return ResponseEntity.ok(list);
    }
}
