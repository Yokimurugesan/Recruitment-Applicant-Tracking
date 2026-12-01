
package ats.model;

import java.util.Objects;

public class Job {

    private int jobId;
    private String title;
    private String companyName;
    private String requiredSkills;
    private double salary;
    private boolean open;

    public Job(int jobId, String title, String companyName,
               String requiredSkills, double salary) {

        if (jobId <= 0) {
            throw new IllegalArgumentException("Invalid job ID.");
        }

        if (title == null || title.isBlank()
                || companyName == null || companyName.isBlank()
                || requiredSkills == null || requiredSkills.isBlank()) {
            throw new IllegalArgumentException("Job details are required.");
        }

        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }

        this.jobId = jobId;
        this.title = title;
        this.companyName = companyName;
        this.requiredSkills = requiredSkills;
        this.salary = salary;
        this.open = true;
    }

    public int getJobId() {
        return jobId;
    }

    public String getTitle() {
        return title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getRequiredSkills() {
        return requiredSkills;
    }

    public double getSalary() {
        return salary;
    }

    public boolean isOpen() {
        return open;
    }

    public void closeJob() {
        open = false;
    }

    public void displayJob() {
        System.out.println("Job ID: " + jobId);
        System.out.println("Title: " + title);
        System.out.println("Company: " + companyName);
        System.out.println("Required Skills: " + requiredSkills);
        System.out.println("Salary: " + salary);
        System.out.println("Status: " + (open ? "Open" : "Closed"));
        System.out.println("----------------------------");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Job)) {
            return false;
        }

        Job other = (Job) obj;
        return jobId == other.jobId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(jobId);
    }
}
