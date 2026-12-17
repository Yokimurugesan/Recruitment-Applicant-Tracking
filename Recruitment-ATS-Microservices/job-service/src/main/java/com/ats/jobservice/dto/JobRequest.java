
package com.ats.jobservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Schema(description = "Request object for creating or updating a job")
public class JobRequest {

    @Schema(
            description = "Job title",
            example = "Java Backend Developer",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Job title is required")
    @Size(max = 150, message = "Title cannot exceed 150 characters")
    private String title;

    @Schema(
            description = "Detailed job description",
            example = "Develop and maintain backend applications using Java and Spring Boot",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Job description is required")
    private String description;

    @Schema(
            description = "Department offering the job",
            example = "Engineering",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Department is required")
    @Size(max = 100)
    private String department;

    @Schema(
            description = "Job location",
            example = "Coimbatore",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Location is required")
    @Size(max = 100)
    private String location;

    @Schema(
            description = "Required experience in years",
            example = "0",
            minimum = "0",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Experience is required")
    @Min(value = 0, message = "Experience cannot be negative")
    private Integer experienceRequired;

    @Schema(
            description = "Annual salary offered",
            example = "350000.00",
            minimum = "0",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @DecimalMin(value = "0.0", message = "Salary cannot be negative")
    @Digits(
            integer = 10,
            fraction = 2,
            message = "Salary must have at most 10 integer and 2 decimal digits"
    )
    private BigDecimal salary;

    public JobRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getExperienceRequired() {
        return experienceRequired;
    }

    public void setExperienceRequired(Integer experienceRequired) {
        this.experienceRequired = experienceRequired;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }
}
