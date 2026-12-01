
package ats.model;

import java.time.LocalDate;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public class Application {

    public enum Stage {
        APPLIED,
        SCREENING,
        INTERVIEW,
        OFFER,
        REJECTED,
        WITHDRAWN
    }

    private int id;
    private Candidate candidate;
    private Job job;
    private Stage stage;
    private LocalDate appliedDate;

    // Stores every stage reached by this application.
    private final Set<Stage> stagesReached =
            EnumSet.of(Stage.APPLIED);

    public Application(int id, Candidate candidate, Job job) {
        this.id = id;
        this.candidate = candidate;
        this.job = job;
        this.stage = Stage.APPLIED;
        this.appliedDate = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public Candidate getCandidate() {
        return candidate;
    }

    public Job getJob() {
        return job;
    }

    public Stage getStage() {
        return stage;
    }

    public LocalDate getAppliedDate() {
        return appliedDate;
    }

    public Set<Stage> getStagesReached() {
        return Collections.unmodifiableSet(stagesReached);
    }

    public void setStage(Stage stage) {

        if (stage == null) {
            throw new IllegalArgumentException(
                    "Application stage cannot be null.");
        }

        this.stage = stage;
        stagesReached.add(stage);
    }

    public void displayApplication() {

        System.out.println("\nApplication ID: " + id);
        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Job: " + job.getTitle());
        System.out.println("Current Stage: " + stage);
        System.out.println("Applied Date: " + appliedDate);
    }
}
