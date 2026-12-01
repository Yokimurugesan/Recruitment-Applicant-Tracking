
package ats.model;

public class Candidate extends User {

    private String skills;
    private String resumeFileName;

    public Candidate(int id, String name, String email,
                     String skills, String resumeFileName) {

        super(id, name, email);

        if (skills == null || skills.isBlank()) {
            throw new IllegalArgumentException("Skills cannot be empty.");
        }

        if (resumeFileName == null || resumeFileName.isBlank()) {
            throw new IllegalArgumentException("Resume is required.");
        }

        this.skills = skills;
        this.resumeFileName = resumeFileName;
    }

    public String getSkills() {
        return skills;
    }

    public String getResumeFileName() {
        return resumeFileName;
    }

    @Override
    public String getRole() {
        return "Candidate";
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Skills: " + skills);
        System.out.println("Resume: " + resumeFileName);
    }
}
