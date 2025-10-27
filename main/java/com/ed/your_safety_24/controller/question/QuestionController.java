package com.ed.your_safety_24.controller.question;

import com.ed.your_safety_24.dto.question.QuestionDto;
import com.ed.your_safety_24.service.question.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.ed.your_safety_24.security.AdminRequired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    @AdminRequired
    public ResponseEntity<QuestionDto> createQuestion(@RequestBody QuestionDto questionDto) {
        QuestionDto createdQuestion = questionService.createQuestion(questionDto);
        return new ResponseEntity<>(createdQuestion, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<QuestionDto>> getAllQuestions() {
        List<QuestionDto> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionDto> getQuestionById(@PathVariable Long id) {
        QuestionDto question = questionService.getQuestionById(id);
        return ResponseEntity.ok(question);
    }

    @PutMapping("/{id}")
    @AdminRequired
    public ResponseEntity<QuestionDto> updateQuestion(@PathVariable Long id, @RequestBody QuestionDto questionDto) {
        QuestionDto updatedQuestion = questionService.updateQuestion(id, questionDto);
        return ResponseEntity.ok(updatedQuestion);
    }

    @DeleteMapping("/{id}")
    @AdminRequired
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/bulk")
    @AdminRequired
    public ResponseEntity<List<QuestionDto>> createQuestions(@RequestBody List<QuestionDto> questionDtos) {
        List<QuestionDto> createdQuestions = questionService.createQuestions(questionDtos);
        return new ResponseEntity<>(createdQuestions, HttpStatus.CREATED);
    }

    @GetMapping("/by-type/{type}")
    public ResponseEntity<List<QuestionDto>> getQuestionsByType(@PathVariable String type) {
        List<QuestionDto> questions = questionService.getQuestionsByType(type);
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/search")
    public ResponseEntity<List<QuestionDto>> searchQuestions(@RequestParam String query) {
        List<QuestionDto> questions = questionService.searchQuestions(query);
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/by-tags")
    public ResponseEntity<List<QuestionDto>> getQuestionsByTags(@RequestParam List<Long> tagIds) {
        List<QuestionDto> questions = questionService.getQuestionsByTags(tagIds);
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/by-difficulty/{difficulty}")
    public ResponseEntity<List<QuestionDto>> getQuestionsByDifficulty(@PathVariable String difficulty) {
        List<QuestionDto> questions = questionService.getQuestionsByDifficulty(difficulty);
        return ResponseEntity.ok(questions);
    }
}
