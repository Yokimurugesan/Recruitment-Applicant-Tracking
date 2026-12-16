package com.assignment.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;

public record StudentRequest(
        @Schema(description = "Student full name", example = "Arun Kumar")
        @NotBlank(message = "Name is required.")
        @Size(min = 2, max = 100, message = "Name must contain 2 to 100 characters.")
        String name,

        @Schema(description = "Unique student email address", example = "arun@example.com")
        @NotBlank(message = "Email is required.")
        @Email(message = "Email must be a valid email address.")
        @Size(max = 150, message = "Email cannot exceed 150 characters.")
        String email,

        @Schema(description = "Student age; must be between 16 and 100", example = "21")
        @NotNull(message = "Age is required.")
        @Min(value = 16, message = "Age must be at least 16.")
        @Max(value = 100, message = "Age cannot exceed 100.")
        Integer age,

        @Schema(description = "Student department", example = "Computer Science")
        @NotBlank(message = "Department is required.")
        @Size(min = 2, max = 80, message = "Department must contain 2 to 80 characters.")
        String department
) {
}
