package com.ed.your_safety_24.service.emergency;

import com.ed.your_safety_24.dto.emergency.EmergencyMemoDto;
import com.ed.your_safety_24.entity.EmergencyMemo;
import com.ed.your_safety_24.enums.SafetyGuideCategory;
import com.ed.your_safety_24.mapper.EmergencyMemoMapper;
import com.ed.your_safety_24.repository.EmergencyMemoRepository;
import com.ed.your_safety_24.exception.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmergencyMemoService {

    private final EmergencyMemoRepository emergencyMemoRepository;
    private final EmergencyMemoMapper mapper;

    @Autowired
    public EmergencyMemoService(EmergencyMemoRepository emergencyMemoRepository, EmergencyMemoMapper mapper) {
        this.emergencyMemoRepository = emergencyMemoRepository;
        this.mapper = mapper;
    }

    @Transactional
    public EmergencyMemoDto createMemo(EmergencyMemoDto memoDto) {
        EmergencyMemo memo = new EmergencyMemo();
        memo.setTitle(memoDto.getTitle());
        memo.setDescription(memoDto.getDescription());
        memo.setCategory(SafetyGuideCategory.valueOf(memoDto.getCategory()));
        memo.setType(com.ed.your_safety_24.enums.SafetyGuideType.valueOf(memoDto.getType()));
        memo.setCourseName(memoDto.getCourseName());
        memo.setCourseId(memoDto.getCourseId());
        memo.setPriority(memoDto.getPriority());
        memo.setFavorited(memoDto.isFavorited());
        memo.setRequiredModuleOrder(memoDto.getRequiredModuleOrder());
        EmergencyMemo savedMemo = emergencyMemoRepository.save(memo);
        return mapper.toDto(savedMemo);
    }

    @Transactional
    public List<EmergencyMemoDto> createMemos(List<EmergencyMemoDto> memoDtos) {
        List<EmergencyMemo> memos = memoDtos.stream()
                .map(dto -> {
                    EmergencyMemo memo = new EmergencyMemo();
                    memo.setTitle(dto.getTitle());
                    memo.setDescription(dto.getDescription());
                    memo.setCategory(SafetyGuideCategory.valueOf(dto.getCategory()));
                    memo.setType(com.ed.your_safety_24.enums.SafetyGuideType.valueOf(dto.getType()));
                    memo.setCourseName(dto.getCourseName());
                    memo.setCourseId(dto.getCourseId());
                    memo.setPriority(dto.getPriority());
                    memo.setFavorited(dto.isFavorited());
                    memo.setRequiredModuleOrder(dto.getRequiredModuleOrder());
                    return memo;
                })
                .collect(Collectors.toList());

        List<EmergencyMemo> savedMemos = emergencyMemoRepository.saveAll(memos);
        return savedMemos.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteMemo(Long id) {
        emergencyMemoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<EmergencyMemoDto> getAllMemos() {
        return emergencyMemoRepository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EmergencyMemoDto getMemoById(Long id) {
        EmergencyMemo memo = emergencyMemoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EmergencyMemo not found: " + id));
        return mapper.toDto(memo);
    }

    @Transactional(readOnly = true)
    public List<EmergencyMemoDto> getMemosByCategory(String category) {
        SafetyGuideCategory cat = SafetyGuideCategory.valueOf(category);
        return emergencyMemoRepository.findByCategory(cat).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EmergencyMemoDto> getRelatedMemos(Long memoId) {
        return emergencyMemoRepository.findByRelatedMemos_Id(memoId).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EmergencyMemoDto> searchMemos(String query) {
        return emergencyMemoRepository
                .findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(query, query)
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public EmergencyMemoDto updateMemo(Long id, EmergencyMemoDto memoDto) {
        EmergencyMemo memo = emergencyMemoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EmergencyMemo not found: " + id));
        memo.setTitle(memoDto.getTitle());
        memo.setDescription(memoDto.getDescription());
        memo.setCategory(SafetyGuideCategory.valueOf(memoDto.getCategory()));
        memo.setType(com.ed.your_safety_24.enums.SafetyGuideType.valueOf(memoDto.getType()));
        memo.setCourseName(memoDto.getCourseName());
        memo.setCourseId(memoDto.getCourseId());
        memo.setPriority(memoDto.getPriority());
        memo.setFavorited(memoDto.isFavorited());
        memo.setRequiredModuleOrder(memoDto.getRequiredModuleOrder());
        EmergencyMemo updated = emergencyMemoRepository.save(memo);
        return mapper.toDto(updated);
    }

    @Transactional
    public EmergencyMemoDto createMemoWithMedia(MultipartFile file, String type, EmergencyMemoDto memoDto)
            throws IOException {
        EmergencyMemoDto created = createMemo(memoDto);
        return created;
    }

    @Transactional(readOnly = true)
    public byte[] generatePDF(Long id) {
        EmergencyMemo memo = emergencyMemoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Memo not found"));
        return new byte[0];
    }

    @Transactional(readOnly = true)
    public byte[] exportMemo(Long id, String format) {
        EmergencyMemo memo = emergencyMemoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Memo not found"));
        return new byte[0];
    }
}
