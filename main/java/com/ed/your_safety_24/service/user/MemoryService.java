package com.ed.your_safety_24.service.user;

import com.ed.your_safety_24.dto.MemoryDTO;
import com.ed.your_safety_24.entity.Course;
import com.ed.your_safety_24.entity.User;
import com.ed.your_safety_24.entity.Memory;
import com.ed.your_safety_24.repository.CourseRepository;
import com.ed.your_safety_24.repository.MemoryRepository;
import com.ed.your_safety_24.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemoryService {

    @Autowired
    private MemoryRepository memoryRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Transactional(readOnly = true)
    public List<MemoryDTO> getUserMemories(String username) {
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new com.ed.your_safety_24.exception.ResourceNotFoundException(
                        "User not found with email: " + username));

        return memoryRepository.findByUserOrderByCreatedAtDesc(user).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public MemoryDTO createMemory(MemoryDTO memoryDTO, String username) {
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new com.ed.your_safety_24.exception.ResourceNotFoundException(
                        "User not found with email: " + username));

        Memory memory = new Memory();
        memory.setTitle(memoryDTO.getTitle());
        memory.setContent(memoryDTO.getContent());
        memory.setUser(user);

        if (memoryDTO.getCourseId() != null) {
            Course course = courseRepository.findById(memoryDTO.getCourseId())
                    .orElseThrow(() -> new com.ed.your_safety_24.exception.ResourceNotFoundException(
                            "Course not found with id: " + memoryDTO.getCourseId()));
            memory.setCourse(course);
        }

        Memory savedMemory = memoryRepository.save(memory);
        return convertToDTO(savedMemory);
    }

    private MemoryDTO convertToDTO(Memory memory) {
        if (memory == null) {
            return null;
        }

        MemoryDTO dto = new MemoryDTO();
        dto.setId(memory.getId());
        dto.setTitle(memory.getTitle());
        dto.setContent(memory.getContent());
        dto.setCreatedAt(memory.getCreatedAt());

        if (memory.getCourse() != null) {
            dto.setCourseId(memory.getCourse().getId());
            dto.setCourseTitle(memory.getCourse().getTitle());
        }

        return dto;
    }
}
