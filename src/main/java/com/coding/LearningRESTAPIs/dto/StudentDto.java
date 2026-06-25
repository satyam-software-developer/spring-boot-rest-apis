package com.coding.LearningRESTAPIs.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO to transfer student data
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    // Unique student ID
    private Long id;
    // Student name
    private String name;
    // Student email
    private String email;
}

