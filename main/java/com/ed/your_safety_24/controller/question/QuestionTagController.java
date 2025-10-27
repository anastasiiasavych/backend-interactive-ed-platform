package com.ed.your_safety_24.controller.question;

import com.ed.your_safety_24.dto.question.QuestionTagDto;
import com.ed.your_safety_24.service.question.QuestionTagService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.ed.your_safety_24.security.AdminRequired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/question-tags")
public class QuestionTagController {

    private final QuestionTagService questionTagService;

    public QuestionTagController(QuestionTagService questionTagService) {
        this.questionTagService = questionTagService;
    }

    @PostMapping
    @AdminRequired
    public ResponseEntity<QuestionTagDto> createTag(@RequestBody QuestionTagDto tagDto) {
        QuestionTagDto createdTag = questionTagService.createTag(tagDto);
        return new ResponseEntity<>(createdTag, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<QuestionTagDto>> getAllTags() {
        List<QuestionTagDto> tags = questionTagService.getAllTags();
        return ResponseEntity.ok(tags);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionTagDto> getTagById(@PathVariable Long id) {
        QuestionTagDto tag = questionTagService.getTagById(id);
        return ResponseEntity.ok(tag);
    }

    @PutMapping("/{id}")
    @AdminRequired
    public ResponseEntity<QuestionTagDto> updateTag(@PathVariable Long id, @RequestBody QuestionTagDto tagDto) {
        QuestionTagDto updatedTag = questionTagService.updateTag(id, tagDto);
        return ResponseEntity.ok(updatedTag);
    }

    @DeleteMapping("/{id}")
    @AdminRequired
    public ResponseEntity<Void> deleteTag(@PathVariable Long id) {
        questionTagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/bulk")
    @AdminRequired
    public ResponseEntity<List<QuestionTagDto>> createTags(@RequestBody List<QuestionTagDto> tagDtos) {
        List<QuestionTagDto> createdTags = questionTagService.createTags(tagDtos);
        return new ResponseEntity<>(createdTags, HttpStatus.CREATED);
    }

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllCategories() {
        List<String> categories = questionTagService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/by-category/{category}")
    public ResponseEntity<List<QuestionTagDto>> getTagsByCategory(@PathVariable String category) {
        List<QuestionTagDto> tags = questionTagService.getTagsByCategory(category);
        return ResponseEntity.ok(tags);
    }

    @GetMapping("/search")
    public ResponseEntity<List<QuestionTagDto>> searchTags(@RequestParam String query) {
        List<QuestionTagDto> tags = questionTagService.searchTags(query);
        return ResponseEntity.ok(tags);
    }
}
