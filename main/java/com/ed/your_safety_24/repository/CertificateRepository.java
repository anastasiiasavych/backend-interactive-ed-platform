package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.Certificate;
import com.ed.your_safety_24.entity.Course;
import com.ed.your_safety_24.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    
    List<Certificate> findByUser(User user);

    
    List<Certificate> findByCourse(Course course);

    
    Optional<Certificate> findByCertificateCode(String certificateCode);

    
    boolean existsByUserAndCourse(User user, Course course);

    
    @Query("SELECT c FROM Certificate c WHERE c.issueDate BETWEEN :startDate AND :endDate")
    List<Certificate> findCertificatesIssuedBetween(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );




}
