package com.ed.your_safety_24.service.user;

import com.ed.your_safety_24.PdfGenerator;
import com.ed.your_safety_24.dto.CertificateDto;
import com.ed.your_safety_24.entity.Certificate;
import com.ed.your_safety_24.entity.Course;
import com.ed.your_safety_24.entity.User;
import com.ed.your_safety_24.exception.ResourceNotFoundException;
import com.ed.your_safety_24.mapper.CertificateMapper;
import com.ed.your_safety_24.repository.CertificateRepository;
import com.ed.your_safety_24.repository.CourseRepository;
import com.ed.your_safety_24.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CertificateService {

    private final CertificateRepository certificateRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final CertificateMapper certificateMapper;
    private final PdfGenerator pdfGenerator;

    private User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User with id " + userId + " not found"));
    }

    private Course findCourseById(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Course with id " + courseId + " not found"));
    }

    // Згенерувати сертифікат
    @Transactional
    public CertificateDto generateCertificate(Long userId, Long courseId) throws IOException {
        User user = findUserById(userId);
        Course course = findCourseById(courseId);

        Certificate certificate = new Certificate();
        certificate.setUser(user);
        certificate.setCourse(course);
        certificate.setIssueDate(LocalDate.now());
        certificate.setCertificateCode(UUID.randomUUID().toString());

        // Зберігаємо сертифікат спочатку для отримання ID
        certificate = certificateRepository.save(certificate);

        // Конвертуємо в DTO для генерації PDF
        CertificateDto certificateDto = certificateMapper.toDto(certificate);

        // Генерація PDF
        byte[] pdfContent = pdfGenerator.generateCertificatePdf(certificateDto);
        certificate.setPdfContent(pdfContent);

        // Оновлюємо сертифікат з PDF-вмістом
        certificate = certificateRepository.save(certificate);
        return certificateMapper.toDto(certificate);
    }

    public List<CertificateDto> getUserCertificates(Long userId) {
        User user = findUserById(userId);
        List<Certificate> certificates = certificateRepository.findByUser(user);
        return certificateMapper.toDtoList(certificates);
    }

    public boolean isCertificateIssued(Long userId, Long courseId) {
        User user = findUserById(userId);
        Course course = findCourseById(courseId);
        return certificateRepository.existsByUserAndCourse(user, course);
    }
}

