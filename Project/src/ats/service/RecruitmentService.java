
package ats.service;

import ats.model.*;
import ats.exception.InvalidApplicationException;

import java.util.*;
import java.util.stream.Collectors;
import java.util.concurrent.CompletableFuture;

public class RecruitmentService {

    private final List<Job> jobs = new ArrayList<>();
    private final List<Candidate> candidates = new ArrayList<>();
    private final List<Application> applications = new ArrayList<>();

    // Prevents duplicate candidate-job applications.
    private final Set<String> applicationKeys = new LinkedHashSet<>();

    // FIFO recruiter review queue.
    private final Queue<Integer> reviewQueue = new ArrayDeque<>();

    private int nextApplicationId = 1;

    public RecruitmentService() {

        jobs.add(new Job(101, "Java Developer",
                "Engineering", "Java, SQL", 2));

        jobs.add(new Job(102, "Backend Developer",
                "Engineering", "Java, REST API", 1));

        jobs.add(new Job(103, "Data Analyst",
                "Analytics", "SQL, Python", 2));
    }

    // FIND METHODS: Every lookup returns Optional.

    public Optional<Candidate> findCandidateById(int candidateId) {

        return candidates.stream()
                .filter(candidate -> candidate.getId() == candidateId)
                .findFirst();
    }

    public Optional<Job> findJobById(int jobId) {

        return jobs.stream()
                .filter(job -> job.getId() == jobId)
                .findFirst();
    }

    public Optional<Application> findApplicationById(int applicationId) {

        return applications.stream()
                .filter(application ->
                        application.getId() == applicationId)
                .findFirst();
    }

    public void showJobs() {

        System.out.println("\n--- Available Jobs ---");

        for (Job job : jobs) {
            if (job.isOpen()) {
                job.displayJob();
            }
        }
    }

    public void showCandidates() {

        System.out.println("\n--- Registered Candidates ---");

        if (candidates.isEmpty()) {
            System.out.println("No candidates registered.");
            return;
        }

        for (Candidate candidate : candidates) {
            candidate.displayDetails();
        }
    }

    public void registerCandidate(Candidate candidate) {

        if (candidate == null) {
            throw new IllegalArgumentException(
                    "Candidate cannot be null.");
        }

        candidates.add(candidate);

        System.out.println("Candidate registered successfully.");
    }

    public void applyForJob(int candidateId, int jobId)
            throws InvalidApplicationException {

        // Optional + orElseThrow for candidate lookup.
        Candidate candidate = findCandidateById(candidateId)
                .orElseThrow(() ->
                        new InvalidApplicationException(
                                "Candidate not found.")
                );

        // Optional + orElseThrow for job lookup.
        Job selectedJob = findJobById(jobId)
                .orElseThrow(() ->
                        new InvalidApplicationException(
                                "Job not found.")
                );

        if (!selectedJob.isOpen()) {
            throw new InvalidApplicationException(
                    "Job is closed.");
        }

        String key = candidateId + "-" + jobId;

        if (!applicationKeys.add(key)) {
            throw new InvalidApplicationException(
                    "Duplicate application is not allowed.");
        }

        Application application = new Application(
                nextApplicationId++, candidate, selectedJob);

        applications.add(application);
        reviewQueue.offer(application.getId());

        System.out.println("Application submitted successfully.");
        System.out.println("Application ID: " + application.getId());
    }

    public void showApplications() {

        System.out.println("\n--- Applications ---");

        if (applications.isEmpty()) {
            System.out.println("No applications submitted.");
            return;
        }

        for (Application application : applications) {
            application.displayApplication();
        }
    }

    // Candidate-specific application status tracking.
    // Day17: Uses ApplicationStatus record.
    public void showApplicationStatus(int candidateId) {

        Optional<Candidate> candidate =
                findCandidateById(candidateId);

        if (candidate.isEmpty()) {
            System.out.println("Candidate not found.");
            return;
        }

        List<Application> candidateApplications =
                applications.stream()
                        .filter(application ->
                                application.getCandidate().getId()
                                        == candidateId)
                        .collect(Collectors.toList());

        System.out.println("\n--- Your Application Status ---");

        if (candidateApplications.isEmpty()) {
            System.out.println(
                    "No applications found for Candidate ID: "
                            + candidateId);
            return;
        }

        for (Application application : candidateApplications) {

            // Create immutable status record.
            ApplicationStatus status = new ApplicationStatus(
                    application.getId(),
                    application.getCandidate().getName(),
                    application.getJob().getTitle(),
                    application.getStage(),
                    application.getAppliedDate()
            );

            System.out.println("Application ID: "
                    + status.applicationId());

            System.out.println("Candidate: "
                    + status.candidateName());

            System.out.println("Job: "
                    + status.jobTitle());

            System.out.println("Current Stage: "
                    + status.currentStage());

            System.out.println("Applied Date: "
                    + status.appliedDate());

            System.out.println("------------------------------");
        }
    }

    public void moveApplication(int applicationId,
                                Application.Stage newStage)
            throws InvalidApplicationException {

        Application application = findApplicationById(applicationId)
                .orElseThrow(() ->
                        new InvalidApplicationException(
                                "Application not found.")
                );

        Application.Stage current = application.getStage();

        if (current == Application.Stage.REJECTED
                || current == Application.Stage.WITHDRAWN
                || current == Application.Stage.OFFER) {

            throw new InvalidApplicationException(
                    "This application is in a final stage.");
        }

        if (newStage == null
                || newStage == Application.Stage.APPLIED
                || newStage == Application.Stage.WITHDRAWN) {

            throw new InvalidApplicationException(
                    "This stage change is not allowed here.");
        }

        application.setStage(newStage);

        System.out.println("Application stage updated.");
    }

    public void processNextReview() {

        Optional<Integer> nextReviewId =
                Optional.ofNullable(reviewQueue.poll());

        nextReviewId.ifPresentOrElse(
                id -> System.out.println(
                        "Next application for review: " + id),

                () -> System.out.println(
                        "Recruiter review queue is empty.")
        );
    }

    public void withdrawApplication(int applicationId)
            throws InvalidApplicationException {

        Application application = findApplicationById(applicationId)
                .orElseThrow(() ->
                        new InvalidApplicationException(
                                "Application not found.")
                );

        if (application.getStage() == Application.Stage.OFFER
                || application.getStage() == Application.Stage.REJECTED
                || application.getStage() == Application.Stage.WITHDRAWN) {

            throw new InvalidApplicationException(
                    "Cannot withdraw a finalized application.");
        }

        application.setStage(Application.Stage.WITHDRAWN);

        applicationKeys.remove(
                application.getCandidate().getId()
                        + "-" + application.getJob().getId());

        System.out.println("Application withdrawn.");
    }

    // Job-wise hiring funnel analytics.
    public void showHiringReport() {

        System.out.println(
                "\n========== HIRING FUNNEL ANALYTICS ==========");

        if (applications.isEmpty()) {
            System.out.println(
                    "No applications available for analytics.");
            return;
        }

        for (Job job : jobs) {

            List<Application> jobApplications = applications.stream()
                    .filter(application ->
                            application.getJob().getId() == job.getId())
                    .collect(Collectors.toList());

            int total = jobApplications.size();

            if (total == 0) {
                continue;
            }

            System.out.println("\nJob ID: " + job.getId());
            System.out.println("Job Title: " + job.getTitle());
            System.out.println("Total Applications: " + total);

            for (Application.Stage stage : Application.Stage.values()) {

                long count = jobApplications.stream()
                        .filter(application ->
                                application.getStagesReached()
                                        .contains(stage))
                        .count();

                double percentage = (count * 100.0) / total;

                System.out.printf(
                        "%-12s : %d applications (%.2f%%)%n",
                        stage, count, percentage);
            }

            System.out.println("---------------------------------------------");
        }

        System.out.println(
                "\nPercentages represent applications that reached each stage.");
    }

    public void closeJob(int jobId)
            throws InvalidApplicationException {

        Job job = findJobById(jobId)
                .orElseThrow(() ->
                        new InvalidApplicationException(
                                "Job not found.")
                );

        job.closeJob();

        System.out.println("Job closed successfully.");
    }

    // Day16: Parallel job availability check using CompletableFuture.
    public void checkJobAvailabilityAsync() {

        System.out.println("\n--- Parallel Job Availability Check ---");

        List<CompletableFuture<String>> checks = jobs.stream()
                .map(job -> CompletableFuture.supplyAsync(() -> {

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException(e);
                    }

                    String status = job.isOpen()
                            ? "Available"
                            : "Closed";

                    return job.getTitle() + " : " + status;
                }))
                .collect(Collectors.toList());

        CompletableFuture.allOf(
                checks.toArray(new CompletableFuture[0])
        ).thenRun(() -> {
            checks.forEach(check ->
                    System.out.println(check.join()));
        }).join();
    }
}
