package com.ed.your_safety_24.controller.question;

import com.ed.your_safety_24.dto.question.QuestionMediaDto;
import com.ed.your_safety_24.entity.QuestionMedia;
import com.ed.your_safety_24.service.question.QuestionMediaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.ed.your_safety_24.security.AdminRequired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/api/question-media")
public class QuestionMediaController {

    private final QuestionMediaService questionMediaService;

    public QuestionMediaController(QuestionMediaService questionMediaService) {
        this.questionMediaService = questionMediaService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @AdminRequired
    public ResponseEntity<QuestionMediaDto> uploadMedia(
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") String type,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "altText", required = false) String altText) throws IOException {
        QuestionMediaDto mediaDto = questionMediaService.uploadMedia(file, type, description, altText);
        return new ResponseEntity<>(mediaDto, HttpStatus.CREATED);
    }

    @PostMapping("/bulk")
    @AdminRequired
    public ResponseEntity<List<QuestionMediaDto>> uploadMultipleMedia(
            @RequestParam("files") MultipartFile[] files,
            @RequestParam("type") String type,
            @RequestParam(value = "descriptions", required = false) String[] descriptions,
            @RequestParam(value = "altTexts", required = false) String[] altTexts) throws IOException {
        List<QuestionMediaDto> mediaDtos = questionMediaService.uploadMultipleMedia(files, type, descriptions,
                altTexts);
        return new ResponseEntity<>(mediaDtos, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getMedia(@PathVariable Long id) throws IOException {
        QuestionMedia media = questionMediaService.getMediaById(id);
        byte[] content = Files.readAllBytes(Path.of(media.getStoragePath()));
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(media.getContentType()))
                .body(content);
    }

    @GetMapping("/by-question/{questionId}")
    public ResponseEntity<List<QuestionMediaDto>> getMediaByQuestion(@PathVariable Long questionId) {
        List<QuestionMediaDto> media = questionMediaService.getMediaByQuestion(questionId);
        return ResponseEntity.ok(media);
    }

    @GetMapping("/by-type/{type}")
    public ResponseEntity<List<QuestionMediaDto>> getMediaByType(@PathVariable String type) {
        List<QuestionMediaDto> media = questionMediaService.getMediaByType(type);
        return ResponseEntity.ok(media);
    }

    @DeleteMapping("/{id}")
    @AdminRequired
    public ResponseEntity<Void> deleteMedia(@PathVariable Long id) {
        questionMediaService.deleteMedia(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/thumbnail/{id}")
    @AdminRequired
    public ResponseEntity<QuestionMediaDto> generateThumbnail(@PathVariable Long id) {
        QuestionMediaDto thumbnail = questionMediaService.generateThumbnail(id);
        return ResponseEntity.ok(thumbnail);
    }
}
