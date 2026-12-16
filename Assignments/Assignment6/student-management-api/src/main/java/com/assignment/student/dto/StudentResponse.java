package com.assignment.student.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record StudentResponse(
        @Schema(description = "Generated student ID", example = "1") Long id,
        @Schema(example = "Arun Kumar") String name,
        @Schema(example = "arun@example.com") String email,
        @Schema(example = "21") Integer age,
        @Schema(example = "Computer Science") String department
) {
}
