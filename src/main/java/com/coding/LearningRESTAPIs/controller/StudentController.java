package com.coding.LearningRESTAPIs.controller;

import com.coding.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.coding.LearningRESTAPIs.dto.StudentDto;
import com.coding.LearningRESTAPIs.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// REST controller for student-related APIs
@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    // Inject StudentService
    private final StudentService studentService;

    // Get all students
    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // Create a new student
    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(
            @RequestBody @Valid AddStudentRequestDto addStudentRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createNewStudent(addStudentRequestDto));
    }

// Delete student
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteAStudent(@PathVariable Long id) {
//        studentService.deleteStudentById(id);
//        return ResponseEntity.noContent().build();
//    }

// Delete student and return success message
//    @DeleteMapping("/{id}")
//    public ResponseEntity<String> deleteAStudent(@PathVariable Long id) {
//        studentService.deleteStudentById(id);
//        return ResponseEntity.ok("Student deleted successfully");
//    }


    // Delete student and return success message
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteAStudent(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Student deleted successfully");
        return ResponseEntity.ok(response);
    }

    // Update student completely
    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(
            @PathVariable Long id,
            @RequestBody AddStudentRequestDto addStudentRequestDto) {
        return ResponseEntity.ok(studentService.updateStudent(id, addStudentRequestDto));
    }

    // Update student partially
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(studentService.updatePartialStudent(id, updates));
    }
}
