package com.coding.LearningRESTAPIs.service;

import com.coding.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.coding.LearningRESTAPIs.dto.StudentDto;

import java.util.List;
import java.util.Map;

// Service interface for Student-related operations
public interface StudentService {

    // Get list of all students
    List<StudentDto> getAllStudents();

    // Get student details by ID
    StudentDto getStudentById(Long id);

    // Create a new student
    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    // Delete student by ID
    void deleteStudentById(Long id);

    // Update full student details
    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    // Partially update student fields
    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
