package com.ed.your_safety_24.service.impl;

import com.ed.your_safety_24.dto.question.QuestionMediaDto;
import com.ed.your_safety_24.entity.QuestionMedia;
import com.ed.your_safety_24.repository.QuestionMediaRepository;
import com.ed.your_safety_24.service.question.QuestionMediaService;
import com.ed.your_safety_24.mapper.QuestionMediaMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.nio.file.Path;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import javax.imageio.ImageIO;
import java.util.List;

@Service
public class QuestionMediaServiceImpl implements QuestionMediaService {

    private static final String UPLOAD_DIR = "uploads";
    private final QuestionMediaRepository mediaRepository;
    private final QuestionMediaMapper mapper;

    public QuestionMediaServiceImpl(QuestionMediaRepository mediaRepository, QuestionMediaMapper questionMediaMapper) {
        this.mediaRepository = mediaRepository;
        this.mapper = questionMediaMapper;
    }

    @Override
    public QuestionMedia uploadMedia(MultipartFile file, Long questionId) {
        try {
            // Ensure upload directory exists
            File dir = new File(UPLOAD_DIR);
            if (!dir.exists())
                dir.mkdirs();
            String original = file.getOriginalFilename();
            File dest = new File(dir, original);
            file.transferTo(dest);
            // Save metadata
            QuestionMedia media = new QuestionMedia();
            media.setQuestionId(questionId);
            media.setFilename(original);
            media.setContentType(file.getContentType());
            media.setSize(file.getSize());
            media.setStoragePath(dest.getAbsolutePath());
            media.setUploadDate(new Date());
            return mediaRepository.save(media);
        } catch (IOException e) {
            throw new com.ed.your_safety_24.exception.ResourceNotFoundException("Error saving file: " + e.getMessage());
        }
    }

    @Override
    public List<QuestionMediaDto> getMediaByQuestion(Long questionId) {
        List<QuestionMedia> mediaList = mediaRepository.findByQuestionId(questionId);
        return mapper.toDtoList(mediaList);
    }

    @Override
    public QuestionMedia getMediaById(Long mediaId) {
        return mediaRepository.findById(mediaId)
                .orElseThrow(() -> new com.ed.your_safety_24.exception.ResourceNotFoundException(
                        "Media not found: " + mediaId));
    }

    @Override
    public List<QuestionMediaDto> getMediaByType(String type) {
        List<QuestionMedia> mediaList = mediaRepository.findByContentTypeContaining(type);
        return mapper.toDtoList(mediaList);
    }

    @Override
    public QuestionMediaDto generateThumbnail(Long mediaId) {
        try {
            QuestionMedia media = getMediaById(mediaId);
            Path path = Path.of(media.getStoragePath());
            BufferedImage img = ImageIO.read(path.toFile());
            int w = 100, h = 100;
            BufferedImage thumb = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = thumb.createGraphics();
            g.drawImage(img, 0, 0, w, h, null);
            g.dispose();
            // Write to byte array
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            ImageIO.write(thumb, "jpg", baos);

            QuestionMediaDto thumbnailDto = new QuestionMediaDto();
            thumbnailDto.setType("image/jpeg");
            thumbnailDto.setContentType("image/jpeg");
            thumbnailDto.setWidth(w);
            thumbnailDto.setHeight(h);
            thumbnailDto.setThumbnailUrl(media.getStoragePath());

            return thumbnailDto;
        } catch (IOException e) {
            throw new com.ed.your_safety_24.exception.ResourceNotFoundException(
                    "Error generating thumbnail: " + e.getMessage());
        }
    }

    @Override
    public QuestionMediaDto uploadMedia(MultipartFile file, String type, String description, String altText) {
        QuestionMedia media = new QuestionMedia();
        media.setType(type);
        media.setDescription(description);
        media.setAltText(altText);

        try {
            String fileName = saveFile(file);
            media.setUrl(fileName);
            QuestionMedia saved = mediaRepository.save(media);
            return mapper.toDto(saved);
        } catch (IOException e) {
            throw new com.ed.your_safety_24.exception.ResourceNotFoundException(
                    "Error uploading media: " + e.getMessage());
        }
    }

    @Override
    public List<QuestionMediaDto> uploadMultipleMedia(MultipartFile[] files, String type, String[] descriptions,
            String[] altTexts) {
        List<QuestionMediaDto> results = new ArrayList<>();
        for (int i = 0; i < files.length; i++) {
            String description = i < descriptions.length ? descriptions[i] : null;
            String altText = i < altTexts.length ? altTexts[i] : null;
            results.add(uploadMedia(files[i], type, description, altText));
        }
        return results;
    }

    @Override
    public void deleteMedia(Long mediaId) {
        mediaRepository.deleteById(mediaId);
    }

    private String saveFile(MultipartFile file) throws IOException {
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        String originalFilename = file.getOriginalFilename();
        File dest = new File(dir, originalFilename);
        file.transferTo(dest);
        return dest.getAbsolutePath();
    }
}
