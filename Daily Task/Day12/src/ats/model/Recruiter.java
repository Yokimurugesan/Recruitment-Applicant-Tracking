
package ats.model;

public class Recruiter extends User {

    private String companyName;

    public Recruiter(int id, String name, String email,
                     String companyName) {

        super(id, name, email);

        if (companyName == null || companyName.isBlank()) {
            throw new IllegalArgumentException(
                    "Company name cannot be empty.");
        }

        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }

    @Override
    public String getRole() {
        return "Recruiter";
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Company: " + companyName);
    }
}
