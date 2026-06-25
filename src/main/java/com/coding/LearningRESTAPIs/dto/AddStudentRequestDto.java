package com.coding.LearningRESTAPIs.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO for creating/updating student data
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddStudentRequestDto {

    // Student name with validation
    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 30, message = "Name should be of length 3 to 30 characters")
    private String name;

    // Student email with validation
    @Email
    @NotBlank(message = "Email is Required")
    private String email;
}

