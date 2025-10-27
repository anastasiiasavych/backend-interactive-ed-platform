package com.ed.your_safety_24.controller.emergency;

import com.ed.your_safety_24.dto.emergency.EmergencyMemoDto;
import com.ed.your_safety_24.service.emergency.EmergencyMemoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.ed.your_safety_24.security.AdminRequired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/emergency-memos")
public class EmergencyMemoController {

    private final EmergencyMemoService emergencyMemoService;

    public EmergencyMemoController(EmergencyMemoService emergencyMemoService) {
        this.emergencyMemoService = emergencyMemoService;
    }

    @PostMapping
    @AdminRequired
    public ResponseEntity<EmergencyMemoDto> createMemo(@RequestBody EmergencyMemoDto memoDto) {
        EmergencyMemoDto createdMemo = emergencyMemoService.createMemo(memoDto);
        return new ResponseEntity<>(createdMemo, HttpStatus.CREATED);
    }

    @PostMapping("/bulk")
    @AdminRequired
    public ResponseEntity<List<EmergencyMemoDto>> createMemos(@RequestBody List<EmergencyMemoDto> memoDtos) {
        List<EmergencyMemoDto> createdMemos = emergencyMemoService.createMemos(memoDtos);
        return new ResponseEntity<>(createdMemos, HttpStatus.CREATED);
    }

    @PostMapping("/media")
    @AdminRequired
    public ResponseEntity<EmergencyMemoDto> createMemoWithMedia(
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") String type,
            @RequestParam("memo") EmergencyMemoDto memoDto) throws IOException {
        EmergencyMemoDto createdMemo = emergencyMemoService.createMemoWithMedia(file, type, memoDto);
        return new ResponseEntity<>(createdMemo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EmergencyMemoDto>> getAllMemos() {
        List<EmergencyMemoDto> memos = emergencyMemoService.getAllMemos();
        return ResponseEntity.ok(memos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmergencyMemoDto> getMemoById(@PathVariable Long id) {
        EmergencyMemoDto memo = emergencyMemoService.getMemoById(id);
        return ResponseEntity.ok(memo);
    }

    @GetMapping("/by-category/{category}")
    public ResponseEntity<List<EmergencyMemoDto>> getMemosByCategory(@PathVariable String category) {
        List<EmergencyMemoDto> memos = emergencyMemoService.getMemosByCategory(category);
        return ResponseEntity.ok(memos);
    }

    @GetMapping("/by-related-memo/{memoId}")
    public ResponseEntity<List<EmergencyMemoDto>> getRelatedMemos(@PathVariable Long memoId) {
        List<EmergencyMemoDto> memos = emergencyMemoService.getRelatedMemos(memoId);
        return ResponseEntity.ok(memos);
    }

    @GetMapping("/search")
    public ResponseEntity<List<EmergencyMemoDto>> searchMemos(@RequestParam String query) {
        List<EmergencyMemoDto> memos = emergencyMemoService.searchMemos(query);
        return ResponseEntity.ok(memos);
    }

    @PutMapping("/{id}")
    @AdminRequired
    public ResponseEntity<EmergencyMemoDto> updateMemo(@PathVariable Long id, @RequestBody EmergencyMemoDto memoDto) {
        EmergencyMemoDto updatedMemo = emergencyMemoService.updateMemo(id, memoDto);
        return ResponseEntity.ok(updatedMemo);
    }

    @DeleteMapping("/{id}")
    @AdminRequired
    public ResponseEntity<Void> deleteMemo(@PathVariable Long id) {
        emergencyMemoService.deleteMemo(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/print/{id}")
    @AdminRequired
    public ResponseEntity<byte[]> printMemo(@PathVariable Long id) {
        byte[] pdf = emergencyMemoService.generatePDF(id);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @PostMapping("/export/{id}")
    @AdminRequired
    public ResponseEntity<byte[]> exportMemo(@PathVariable Long id, @RequestParam String format) {
        byte[] content = emergencyMemoService.exportMemo(id, format);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(content);
    }
}
