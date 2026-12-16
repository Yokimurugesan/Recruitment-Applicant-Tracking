package com.assignment.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

public record StudentPatchRequest(
        @Pattern(regexp = ".*\\S.*", message = "Name cannot be blank.")
        @Size(min = 2, max = 100, message = "Name must contain 2 to 100 characters.")
        String name,

        @Pattern(regexp = ".*\\S.*", message = "Email cannot be blank.")
        @Email(message = "Email must be a valid email address.")
        @Size(max = 150, message = "Email cannot exceed 150 characters.")
        String email,

        @Schema(description = "Optional age between 16 and 100", example = "22")
        @Min(value = 16, message = "Age must be at least 16.")
        @Max(value = 100, message = "Age cannot exceed 100.")
        Integer age,

        @Pattern(regexp = ".*\\S.*", message = "Department cannot be blank.")
        @Size(min = 2, max = 80, message = "Department must contain 2 to 80 characters.")
        String department
) {
}
