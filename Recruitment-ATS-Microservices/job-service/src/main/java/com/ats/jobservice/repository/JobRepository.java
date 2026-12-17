
package com.ats.jobservice.repository;

import com.ats.jobservice.entity.Job;
import com.ats.jobservice.entity.JobStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {

    Page<Job> findByStatus(JobStatus status, Pageable pageable);

    Page<Job> findByDepartmentIgnoreCase(
            String department,
            Pageable pageable
    );

    Page<Job> findByLocationIgnoreCase(
            String location,
            Pageable pageable
    );
}
