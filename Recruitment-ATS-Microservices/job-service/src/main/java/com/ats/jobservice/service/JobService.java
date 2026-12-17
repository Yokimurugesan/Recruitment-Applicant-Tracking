
package com.ats.jobservice.service;

import com.ats.jobservice.dto.JobRequest;
import com.ats.jobservice.dto.JobResponse;
import com.ats.jobservice.entity.Job;
import com.ats.jobservice.entity.JobStatus;
import com.ats.jobservice.exception.JobNotFoundException;
import com.ats.jobservice.repository.JobRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@Transactional
public class JobService {

    private final JobRepository jobRepository;

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "id",
            "title",
            "department",
            "location",
            "experienceRequired",
            "salary",
            "status",
            "createdAt",
            "updatedAt"
    );

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    // GET CURRENT AUTHENTICATED USER ID
    private Long getCurrentUserId() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null ||
                !(authentication.getPrincipal() instanceof Jwt jwt)) {
            throw new AccessDeniedException("Valid JWT authentication required");
        }

        Number userId = jwt.getClaim("userId");

        if (userId == null) {
            throw new AccessDeniedException("User ID missing from JWT");
        }

        return userId.longValue();
    }

    // CHECK WHETHER CURRENT USER IS ADMIN
    private boolean isAdmin() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return authentication != null &&
                authentication.getAuthorities().stream()
                        .anyMatch(authority ->
                                authority.getAuthority().equals("ROLE_ADMIN"));
    }

    // CHECK JOB OWNERSHIP
    private void validateJobOwnership(Job job) {

        if (isAdmin()) {
            return;
        }

        Long currentUserId = getCurrentUserId();

        if (job.getCreatedBy() == null ||
                !job.getCreatedBy().equals(currentUserId)) {
            throw new AccessDeniedException(
                    "You are not allowed to modify this job"
            );
        }
    }

    private void validateSort(Pageable pageable) {

        pageable.getSort().forEach(order -> {
            if (!ALLOWED_SORT_FIELDS.contains(order.getProperty())) {
                throw new IllegalArgumentException(
                        "Sorting by '" + order.getProperty()
                                + "' is not allowed."
                );
            }
        });
    }

    // CREATE JOB
    public JobResponse createJob(JobRequest request) {

        Long currentUserId = getCurrentUserId();

        Job job = new Job();

        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setDepartment(request.getDepartment());
        job.setLocation(request.getLocation());
        job.setExperienceRequired(request.getExperienceRequired());
        job.setSalary(request.getSalary());

        job.setCreatedBy(currentUserId);
        job.setUpdatedBy(currentUserId);

        Job savedJob = jobRepository.saveAndFlush(job);

        return mapToResponse(savedJob);
    }

    // GET ALL JOBS
    @Transactional(readOnly = true)
    public Page<JobResponse> getAllJobs(Pageable pageable) {

        validateSort(pageable);

        return jobRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    // GET JOB BY ID
    @Transactional(readOnly = true)
    public JobResponse getJobById(Long id) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(id));

        return mapToResponse(job);
    }

    // FILTER BY STATUS
    @Transactional(readOnly = true)
    public Page<JobResponse> getJobsByStatus(
            JobStatus status, Pageable pageable) {

        validateSort(pageable);

        return jobRepository.findByStatus(status, pageable)
                .map(this::mapToResponse);
    }

    // FILTER BY DEPARTMENT
    @Transactional(readOnly = true)
    public Page<JobResponse> getJobsByDepartment(
            String department, Pageable pageable) {

        validateSort(pageable);

        return jobRepository.findByDepartmentIgnoreCase(
                department, pageable
        ).map(this::mapToResponse);
    }

    // FILTER BY LOCATION
    @Transactional(readOnly = true)
    public Page<JobResponse> getJobsByLocation(
            String location, Pageable pageable) {

        validateSort(pageable);

        return jobRepository.findByLocationIgnoreCase(
                location, pageable
        ).map(this::mapToResponse);
    }

    // UPDATE JOB
    public JobResponse updateJob(Long id, JobRequest request) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(id));

        validateJobOwnership(job);

        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setDepartment(request.getDepartment());
        job.setLocation(request.getLocation());
        job.setExperienceRequired(request.getExperienceRequired());
        job.setSalary(request.getSalary());

        job.setUpdatedBy(getCurrentUserId());

        jobRepository.saveAndFlush(job);

        Job updatedJob = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(id));

        return mapToResponse(updatedJob);
    }

    // UPDATE JOB STATUS
    public JobResponse updateJobStatus(Long id, JobStatus status) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(id));

        validateJobOwnership(job);

        job.setStatus(status);
        job.setUpdatedBy(getCurrentUserId());

        jobRepository.saveAndFlush(job);

        Job updatedJob = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(id));

        return mapToResponse(updatedJob);
    }

    // DELETE JOB
    public void deleteJob(Long id) {

        if (!jobRepository.existsById(id)) {
            throw new JobNotFoundException(id);
        }

        jobRepository.deleteById(id);
    }

    // ENTITY TO RESPONSE DTO
    private JobResponse mapToResponse(Job job) {

        return new JobResponse(
                job.getId(),
                job.getTitle(),
                job.getDescription(),
                job.getDepartment(),
                job.getLocation(),
                job.getExperienceRequired(),
                job.getSalary(),
                job.getStatus(),
                job.getCreatedAt(),
                job.getUpdatedAt()
        );
    }
}
