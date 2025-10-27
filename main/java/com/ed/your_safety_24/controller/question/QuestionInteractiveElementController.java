package com.ed.your_safety_24.controller.question;

import com.ed.your_safety_24.dto.question.QuestionInteractiveElementDto;
import com.ed.your_safety_24.service.question.QuestionInteractiveElementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.ed.your_safety_24.security.AdminRequired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interactive-elements")
public class QuestionInteractiveElementController {

    private final QuestionInteractiveElementService interactiveElementService;

    public QuestionInteractiveElementController(QuestionInteractiveElementService interactiveElementService) {
        this.interactiveElementService = interactiveElementService;
    }

    @PostMapping
    @AdminRequired
    public ResponseEntity<QuestionInteractiveElementDto> createElement(
            @RequestBody QuestionInteractiveElementDto elementDto) {
        QuestionInteractiveElementDto createdElement = interactiveElementService.createElement(elementDto);
        return new ResponseEntity<>(createdElement, HttpStatus.CREATED);
    }

    @PostMapping("/bulk")
    @AdminRequired
    public ResponseEntity<List<QuestionInteractiveElementDto>> createElements(
            @RequestBody List<QuestionInteractiveElementDto> elementDtos) {
        List<QuestionInteractiveElementDto> createdElements = interactiveElementService.createElements(elementDtos);
        return new ResponseEntity<>(createdElements, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<QuestionInteractiveElementDto>> getAllElements() {
        List<QuestionInteractiveElementDto> elements = interactiveElementService.getAllElements();
        return ResponseEntity.ok(elements);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionInteractiveElementDto> getElementById(@PathVariable Long id) {
        QuestionInteractiveElementDto element = interactiveElementService.getElementById(id);
        return ResponseEntity.ok(element);
    }

    @GetMapping("/by-question/{questionId}")
    public ResponseEntity<List<QuestionInteractiveElementDto>> getElementsByQuestion(@PathVariable Long questionId) {
        List<QuestionInteractiveElementDto> elements = interactiveElementService.getElementsByQuestion(questionId);
        return ResponseEntity.ok(elements);
    }

    @GetMapping("/by-type/{type}")
    public ResponseEntity<List<QuestionInteractiveElementDto>> getElementsByType(@PathVariable String type) {
        List<QuestionInteractiveElementDto> elements = interactiveElementService.getElementsByType(type);
        return ResponseEntity.ok(elements);
    }

    @GetMapping("/search")
    public ResponseEntity<List<QuestionInteractiveElementDto>> searchElements(@RequestParam String query) {
        List<QuestionInteractiveElementDto> elements = interactiveElementService.searchElements(query);
        return ResponseEntity.ok(elements);
    }

    @PutMapping("/{id}")
    @AdminRequired
    public ResponseEntity<QuestionInteractiveElementDto> updateElement(@PathVariable Long id,
            @RequestBody QuestionInteractiveElementDto elementDto) {
        QuestionInteractiveElementDto updatedElement = interactiveElementService.updateElement(id, elementDto);
        return ResponseEntity.ok(updatedElement);
    }

    @DeleteMapping("/{id}")
    @AdminRequired
    public ResponseEntity<Void> deleteElement(@PathVariable Long id) {
        interactiveElementService.deleteElement(id);
        return ResponseEntity.noContent().build();
    }
}
