
package ats.app;

import ats.model.*;
import ats.service.RecruitmentService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ATSApplication {

    private static final Scanner scanner = new Scanner(System.in);
    private static final RecruitmentService service =
            new RecruitmentService();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println(" RECRUITMENT TRACKING SYSTEM");
            System.out.println("================================");
            System.out.println("1. Candidate Portal");
            System.out.println("2. Recruiter Portal");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt();

            try {
                switch (choice) {

                    case 1:
                        candidateMenu();
                        break;

                    case 2:
                        recruiterMenu();
                        break;

                    case 0:
                        running = false;
                        System.out.println("Application closed.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (IllegalArgumentException
                     | IllegalStateException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    // CANDIDATE PORTAL

    private static void candidateMenu() {

        boolean running = true;

        while (running) {

            System.out.println("\n===== CANDIDATE PORTAL =====");
            System.out.println("1. Register Candidate");
            System.out.println("2. View Available Jobs");
            System.out.println("3. Apply for Job");
            System.out.println("4. View My Applications");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            int choice = readInt();

            try {
                switch (choice) {

                    case 1:
                        registerCandidate();
                        break;

                    case 2:
                        service.displayJobs();
                        break;

                    case 3:
                        applyForJob();
                        break;

                    case 4:
                        System.out.print("Candidate ID: ");
                        int candidateId = readInt();

                        List<Application> applications =
                                service.getCandidateApplications(
                                        candidateId);

                        service.displayApplications(applications);
                        break;

                    case 0:
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (IllegalArgumentException
                     | IllegalStateException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void registerCandidate() {

        System.out.print("Candidate ID: ");
        int id = readInt();

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Skills: ");
        String skills = scanner.nextLine().trim();

        System.out.print("Resume filename: ");
        String resume = scanner.nextLine().trim();

        Candidate candidate = new Candidate(
                id, name, email, skills, resume);

        service.registerCandidate(candidate);
    }

    private static void applyForJob() {

        System.out.print("Candidate ID: ");
        int candidateId = readInt();

        System.out.print("Job ID: ");
        int jobId = readInt();

        Application application =
                service.applyForJob(candidateId, jobId);

        System.out.println("Application submitted successfully.");
        application.displayApplication();
    }

    // RECRUITER PORTAL

    private static void recruiterMenu() {

        boolean running = true;

        while (running) {

            System.out.println("\n===== RECRUITER PORTAL =====");
            System.out.println("1. View All Applications");
            System.out.println("2. Search Application");
            System.out.println("3. Update Application Stage");
            System.out.println("4. View Hiring Report");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            int choice = readInt();

            try {
                switch (choice) {

                    case 1:
                        service.displayApplications(
                                service.getAllApplications());
                        break;

                    case 2:
                        System.out.print("Application ID: ");
                        int applicationId = readInt();

                        service.findApplication(
                                applicationId).displayApplication();
                        break;

                    case 3:
                        updateApplicationStage();
                        break;

                    case 4:
                        viewHiringReport();
                        break;

                    case 0:
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (IllegalArgumentException
                     | IllegalStateException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void updateApplicationStage() {

        System.out.print("Application ID: ");
        int applicationId = readInt();

        System.out.println("Available stages:");

        for (Application.Stage stage : Application.Stage.values()) {
            System.out.println(stage);
        }

        System.out.print("Enter new stage: ");

        Application.Stage stage = Application.Stage.valueOf(
                scanner.nextLine().trim().toUpperCase());

        service.updateApplicationStage(applicationId, stage);
    }

    private static void viewHiringReport() {

        System.out.print("Job ID: ");
        int jobId = readInt();

        service.displayHiringReport(jobId);
    }

    // INPUT VALIDATION

    private static int readInt() {

        while (true) {

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.print(
                        "Invalid number. Enter again: ");
            }
        }
    }
}

