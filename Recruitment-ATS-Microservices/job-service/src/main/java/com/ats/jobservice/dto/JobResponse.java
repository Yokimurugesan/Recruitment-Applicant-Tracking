
package com.ats.jobservice.dto;

import com.ats.jobservice.entity.JobStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Response containing job details")
public class JobResponse {

    @Schema(description = "Unique job ID", example = "1")
    private Long id;

    @Schema(description = "Job title", example = "Java Backend Developer")
    private String title;

    @Schema(description = "Job description", example = "Develop backend applications using Java")
    private String description;

    @Schema(description = "Department", example = "Engineering")
    private String department;

    @Schema(description = "Job location", example = "Coimbatore")
    private String location;

    @Schema(description = "Required experience in years", example = "0")
    private Integer experienceRequired;

    @Schema(description = "Annual salary", example = "350000.00")
    private BigDecimal salary;

    @Schema(description = "Current job status", example = "OPEN")
    private JobStatus status;

    @Schema(description = "Job creation timestamp", example = "2026-12-17T10:30:00")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp", example = "2026-12-17T11:30:00")
    private LocalDateTime updatedAt;

    public JobResponse() {
    }

    public JobResponse(
            Long id,
            String title,
            String description,
            String department,
            String location,
            Integer experienceRequired,
            BigDecimal salary,
            JobStatus status,
            LocalDateTime createdAt,
            LocalDateTime updatedAt) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.department = department;
        this.location = location;
        this.experienceRequired = experienceRequired;
        this.salary = salary;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDepartment() {
        return department;
    }

    public String getLocation() {
        return location;
    }

    public Integer getExperienceRequired() {
        return experienceRequired;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public JobStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
