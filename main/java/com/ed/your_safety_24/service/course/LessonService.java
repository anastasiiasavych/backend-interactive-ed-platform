package com.ed.your_safety_24.service.course;

import com.ed.your_safety_24.dto.course.LessonCreateDto;
import com.ed.your_safety_24.entity.Lesson;
import com.ed.your_safety_24.entity.ContentItem;
import com.ed.your_safety_24.repository.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LessonService {
    private final LessonRepository lessonRepository;

    public Lesson createLesson(LessonCreateDto dto) {
        Lesson lesson = new Lesson();
        lesson.setTitle(dto.getTitle());
        lesson.setContentText(dto.getDescription());
        lesson.setPassingScore(0);
        if (dto.getContent() != null) {
            for (var itemDto : dto.getContent()) {
                ContentItem item = new ContentItem();
                item.setType(itemDto.getType());
                item.setTitle(itemDto.getTitle());
                item.setContent(itemDto.getContent());
                item.setMediaUrl(itemDto.getMediaUrl());
                item.setDurationMinutes(itemDto.getDurationMinutes());
                item.setRequired(itemDto.isRequired());
                item.setOrderNumber(itemDto.getOrderNumber());
                item.setPassingScore(itemDto.getPassingScore() != null ? itemDto.getPassingScore() : 0);
                item.setLesson(lesson);
                lesson.getContentItems().add(item);
            }
        }
        return lessonRepository.save(lesson);
    }
}

