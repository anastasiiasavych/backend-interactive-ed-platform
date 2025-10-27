package com.ed.your_safety_24.service.question;

import com.ed.your_safety_24.dto.question.QuestionMediaDto;
import org.springframework.web.multipart.MultipartFile;
import com.ed.your_safety_24.entity.QuestionMedia;
import java.util.List;

/** Service for handling question media operations */
public interface QuestionMediaService {
    QuestionMedia uploadMedia(MultipartFile file, Long questionId);

    QuestionMediaDto uploadMedia(MultipartFile file, String type, String description, String altText);

    List<QuestionMediaDto> uploadMultipleMedia(MultipartFile[] files, String type, String[] descriptions,
            String[] altTexts);

    List<QuestionMediaDto> getMediaByQuestion(Long questionId);

    QuestionMedia getMediaById(Long mediaId);

    List<QuestionMediaDto> getMediaByType(String type);

    QuestionMediaDto generateThumbnail(Long mediaId);

    void deleteMedia(Long mediaId);
}

