package com.coding.LearningRESTAPIs.repository;

import com.coding.LearningRESTAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repository layer for Student entity
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Provides built-in CRUD operations
}
