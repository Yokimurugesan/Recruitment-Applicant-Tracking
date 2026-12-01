
package ats.model;

import java.time.LocalDate;
import java.util.Objects;

public class Application {

    public enum Stage {
        APPLIED,
        SCREENING,
        INTERVIEW,
        OFFER,
        REJECTED,
        WITHDRAWN
    }

    private int applicationId;
    private Candidate candidate;
    private Job job;
    private LocalDate appliedDate;
    private Stage stage;

    public Application(int applicationId, Candidate candidate, Job job) {

        if (applicationId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid application ID.");
        }

        if (candidate == null || job == null) {
            throw new IllegalArgumentException(
                    "Candidate and Job are required.");
        }

        this.applicationId = applicationId;
        this.candidate = candidate;
        this.job = job;
        this.appliedDate = LocalDate.now();
        this.stage = Stage.APPLIED;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public Candidate getCandidate() {
        return candidate;
    }

    public Job getJob() {
        return job;
    }

    public LocalDate getAppliedDate() {
        return appliedDate;
    }

    public Stage getStage() {
        return stage;
    }

    public void updateStage(Stage stage) {

        if (stage == null) {
            throw new IllegalArgumentException(
                    "Application stage cannot be null.");
        }

        if (this.stage == Stage.REJECTED
                || this.stage == Stage.WITHDRAWN
                || this.stage == Stage.OFFER) {
            throw new IllegalStateException(
                    "This application has reached a final stage.");
        }

        this.stage = stage;
    }

    public void displayApplication() {
        System.out.println("Application ID: " + applicationId);
        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Job: " + job.getTitle());
        System.out.println("Applied Date: " + appliedDate);
        System.out.println("Current Stage: " + stage);
        System.out.println("----------------------------");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Application)) {
            return false;
        }

        Application other = (Application) obj;
        return applicationId == other.applicationId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(applicationId);
    }
}
