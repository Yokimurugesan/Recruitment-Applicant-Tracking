
package ats.service;

import ats.model.*;
import ats.repository.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

public class RecruitmentService {

    private final CandidateRepository candidateRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    private int nextApplicationId = 1;

    public RecruitmentService() {

        candidateRepository = new CandidateRepository();
        jobRepository = new JobRepository();
        applicationRepository = new ApplicationRepository();

        loadSampleJobs();
    }

    private void loadSampleJobs() {

        jobRepository.save(new Job(
                101, "Java Developer", "ABC Technologies",
                "Java, SQL, OOP", 450000));

        jobRepository.save(new Job(
                102, "Backend Developer", "XYZ Solutions",
                "Java, Spring Boot, SQL", 500000));

        jobRepository.save(new Job(
                103, "Software Engineer", "Tech Innovations",
                "Java, DSA, OOP", 600000));
    }

    // CANDIDATE FLOW

    public void registerCandidate(Candidate candidate) {
        candidateRepository.save(candidate);
        System.out.println("Candidate registered successfully.");
    }

    public List<Job> getAvailableJobs() {
        return jobRepository.findOpenJobs();
    }

    public Application applyForJob(int candidateId, int jobId) {

        Candidate candidate =
                candidateRepository.findById(candidateId);

        if (candidate == null) {
            throw new IllegalArgumentException(
                    "Candidate not found.");
        }

        Job job = jobRepository.findById(jobId);

        if (job == null || !job.isOpen()) {
            throw new IllegalArgumentException(
                    "Job not found or currently closed.");
        }

        Application application = new Application(
                nextApplicationId, candidate, job);

        applicationRepository.save(application);
        nextApplicationId++;

        return application;
    }

    public List<Application> getCandidateApplications(int candidateId) {

        if (candidateRepository.findById(candidateId) == null) {
            throw new IllegalArgumentException(
                    "Candidate not found.");
        }

        return applicationRepository.findByCandidateId(candidateId);
    }

    // RECRUITER FLOW

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Application findApplication(int applicationId) {

        Application application =
                applicationRepository.findById(applicationId);

        if (application == null) {
            throw new IllegalArgumentException(
                    "Application not found.");
        }

        return application;
    }

    public void updateApplicationStage(
            int applicationId, Application.Stage newStage) {

        Application application = findApplication(applicationId);
        application.updateStage(newStage);

        System.out.println(
                "Application stage updated to " + newStage);
    }

    public Map<Application.Stage, Long> getHiringReport(int jobId) {

        Job job = jobRepository.findById(jobId);

        if (job == null) {
            throw new IllegalArgumentException("Job not found.");
        }

        List<Application> jobApplications =
                applicationRepository.findAll()
                        .stream()
                        .filter(app -> app.getJob().getJobId() == jobId)
                        .collect(Collectors.toList());

        Map<Application.Stage, Long> report = new HashMap<>();

        for (Application.Stage stage : Application.Stage.values()) {

            long count = jobApplications.stream()
                    .filter(app -> app.getStage() == stage)
                    .count();

            report.put(stage, count);
        }

        return report;
    }

    // DISPLAY METHODS

    public void displayJobs() {

        List<Job> jobs = getAvailableJobs();

        if (jobs.isEmpty()) {
            System.out.println("No open jobs available.");
            return;
        }

        for (Job job : jobs) {
            job.displayJob();
        }
    }

    public void displayApplications(List<Application> applications) {

        if (applications.isEmpty()) {
            System.out.println("No applications found.");
            return;
        }

        for (Application application : applications) {
            application.displayApplication();
        }
    }

    public void displayHiringReport(int jobId) {

        Map<Application.Stage, Long> report =
                getHiringReport(jobId);

        System.out.println("\n===== HIRING REPORT =====");
        System.out.println("Job ID: " + jobId);

        for (Application.Stage stage : Application.Stage.values()) {
            System.out.println(stage + ": " + report.get(stage));
        }
    }
}
