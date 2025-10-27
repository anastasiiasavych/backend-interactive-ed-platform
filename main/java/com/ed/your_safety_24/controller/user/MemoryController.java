package com.ed.your_safety_24.controller.user;

import com.ed.your_safety_24.dto.MemoryDTO;
import com.ed.your_safety_24.service.user.MemoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing user memories.
 */

@RestController
@RequestMapping("/api/user")
public class MemoryController {

    @Autowired
    private MemoryService memoryService;

    @GetMapping("/memories")
    public ResponseEntity<List<MemoryDTO>> getUserMemories() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        List<MemoryDTO> memories = memoryService.getUserMemories(username);
        return ResponseEntity.ok(memories);
    }

    @PostMapping("/memories")
    public ResponseEntity<MemoryDTO> createMemory(@RequestBody MemoryDTO memoryDTO) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        MemoryDTO createdMemory = memoryService.createMemory(memoryDTO, username);
        return ResponseEntity.ok(createdMemory);
    }
}
