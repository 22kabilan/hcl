package com.example.studentservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Schema(description = "Request payload for creating or fully replacing a student record")
public record StudentRequest(
        @Schema(example = "Aarav")
        @NotBlank(message = "First name is required")
        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        String firstName,

        @Schema(example = "Sharma")
        @NotBlank(message = "Last name is required")
        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        String lastName,

        @Schema(example = "aarav.sharma@university.edu")
        @NotBlank(message = "Email is required")
        @Email(message = "Email must be a valid address")
        String email,

        @Schema(example = "Computer Science")
        @NotBlank(message = "Department is required")
        @Size(max = 100, message = "Department cannot exceed 100 characters")
        String department,

        @Schema(example = "3.85")
        @NotNull(message = "GPA is required")
        @DecimalMin(value = "0.0", message = "GPA must be at least 0.0")
        @DecimalMax(value = "4.0", message = "GPA cannot exceed 4.0")
        Double gpa,

        @Schema(example = "2026-08-15")
        @NotNull(message = "Enrollment date is required")
        @PastOrPresent(message = "Enrollment date cannot be in the future")
        LocalDate enrollmentDate
) {}
