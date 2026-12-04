
package ats.model;

import java.time.LocalDate;

public record ApplicationStatus(
        int applicationId,
        String candidateName,
        String jobTitle,
        Application.Stage currentStage,
        LocalDate appliedDate) {

    public ApplicationStatus {

        if (applicationId <= 0) {
            throw new IllegalArgumentException(
                    "Application ID must be positive.");
        }

        if (candidateName == null || candidateName.isBlank()) {
            throw new IllegalArgumentException(
                    "Candidate name cannot be empty.");
        }

        if (jobTitle == null || jobTitle.isBlank()) {
            throw new IllegalArgumentException(
                    "Job title cannot be empty.");
        }

        if (currentStage == null || appliedDate == null) {
            throw new IllegalArgumentException(
                    "Stage and applied date cannot be null.");
        }

        candidateName = candidateName.strip();
        jobTitle = jobTitle.strip();
    }
}
