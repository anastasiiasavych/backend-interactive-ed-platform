package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    java.util.Optional<User> findByEmail(String email);
    
    boolean existsByIdAndEnrolledCourses_Id(Long userId, Long courseId);
}
