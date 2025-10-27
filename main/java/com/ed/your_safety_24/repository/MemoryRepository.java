package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.User;
import com.ed.your_safety_24.entity.Memory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemoryRepository extends JpaRepository<Memory, Long> {
    List<Memory> findByUserOrderByCreatedAtDesc(User user);

    List<Memory> findByUserAndCourseIdOrderByCreatedAtDesc(User user, Long courseId);
}
