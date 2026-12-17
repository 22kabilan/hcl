package com.example.studentservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

@Schema(description = "Student record response payload")
public record StudentResponse(
        @Schema(example = "1") Long id,
        @Schema(example = "Aarav") String firstName,
        @Schema(example = "Sharma") String lastName,
        @Schema(example = "aarav.sharma@university.edu") String email,
        @Schema(example = "Computer Science") String department,
        @Schema(example = "3.85") Double gpa,
        @Schema(example = "2026-08-15") LocalDate enrollmentDate
) {}
