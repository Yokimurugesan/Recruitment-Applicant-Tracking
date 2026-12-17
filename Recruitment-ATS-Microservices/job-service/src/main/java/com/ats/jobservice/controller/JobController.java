
package com.ats.jobservice.controller;

import com.ats.jobservice.dto.JobRequest;
import com.ats.jobservice.dto.JobResponse;
import com.ats.jobservice.entity.JobStatus;
import com.ats.jobservice.service.JobService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
@Tag(
        name = "Job Management",
        description = "APIs for managing job postings in the Recruitment ATS"
)
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    @Operation(
            summary = "Create a job",
            description = "Creates a new job posting"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Job created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid job details")
    })
    public ResponseEntity<JobResponse> createJob(
            @Valid @RequestBody JobRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(jobService.createJob(request));
    }

    @GetMapping
    @Operation(
            summary = "Get all jobs",
            description = "Retrieves jobs with pagination and sorting"
    )
    @ApiResponse(responseCode = "200", description = "Jobs retrieved successfully")
    public ResponseEntity<Page<JobResponse>> getAllJobs(
            @PageableDefault(
                    size = 10,
                    sort = "createdAt",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        return ResponseEntity.ok(jobService.getAllJobs(pageable));
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get job by ID",
            description = "Retrieves a specific job using its ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Job found"),
            @ApiResponse(responseCode = "404", description = "Job not found")
    })
    public ResponseEntity<JobResponse> getJobById(@PathVariable Long id) {

        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @GetMapping("/status/{status}")
    @Operation(
            summary = "Filter jobs by status",
            description = "Retrieves jobs matching OPEN, CLOSED or ON_HOLD status"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jobs retrieved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid job status")
    })
    public ResponseEntity<Page<JobResponse>> getJobsByStatus(
            @PathVariable JobStatus status,
            Pageable pageable) {

        return ResponseEntity.ok(
                jobService.getJobsByStatus(status, pageable)
        );
    }

    @GetMapping("/department/{department}")
    @Operation(
            summary = "Filter jobs by department",
            description = "Retrieves jobs belonging to a department"
    )
    @ApiResponse(responseCode = "200", description = "Jobs retrieved successfully")
    public ResponseEntity<Page<JobResponse>> getJobsByDepartment(
            @PathVariable String department,
            Pageable pageable) {

        return ResponseEntity.ok(
                jobService.getJobsByDepartment(department, pageable)
        );
    }

    @GetMapping("/location/{location}")
    @Operation(
            summary = "Filter jobs by location",
            description = "Retrieves jobs based on their location"
    )
    @ApiResponse(responseCode = "200", description = "Jobs retrieved successfully")
    public ResponseEntity<Page<JobResponse>> getJobsByLocation(
            @PathVariable String location,
            Pageable pageable) {

        return ResponseEntity.ok(
                jobService.getJobsByLocation(location, pageable)
        );
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update a job",
            description = "Updates all editable details of an existing job"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Job updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid job details"),
            @ApiResponse(responseCode = "404", description = "Job not found")
    })
    public ResponseEntity<JobResponse> updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobRequest request) {

        return ResponseEntity.ok(
                jobService.updateJob(id, request)
        );
    }

    @PatchMapping("/{id}/status")
    @Operation(
            summary = "Update job status",
            description = "Changes the status of a job without updating its other details"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Job status updated successfully"),
            @ApiResponse(responseCode = "404", description = "Job not found")
    })
    public ResponseEntity<JobResponse> updateJobStatus(
            @PathVariable Long id,
            @RequestParam JobStatus status) {

        return ResponseEntity.ok(
                jobService.updateJobStatus(id, status)
        );
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a job",
            description = "Permanently deletes a job posting using its ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Job deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Job not found")
    })
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {

        jobService.deleteJob(id);

        return ResponseEntity.noContent().build();
    }
}
