# Day12 – Core Java Assessment
## Recruitment & Applicant Tracking System (ATS)

### Project Overview
A console-based Recruitment & Applicant Tracking System developed using Core Java. The application supports candidate registration, job applications, recruiter application management, and hiring reports.

### Core Features

**1. Candidate Portal**
- Register candidates with personal details, skills, and resume filename.
- View available job openings.
- Apply for available jobs.
- View application history and current status.
- Prevent duplicate applications.

**2. Recruiter Portal**
- View all candidate applications.
- Search applications using Application ID.
- Update application stages.
- Generate hiring reports for individual jobs.

### Application Stages
- APPLIED
- SCREENING
- INTERVIEW
- OFFER
- REJECTED
- WITHDRAWN

### Technologies Used
- Java
- Object-Oriented Programming
- Java Collections Framework
- Exception Handling
- Java Streams
- LocalDate API

### Project Structure

```text
Day12/
└── src/
    └── ats/
        ├── app/
        │   └── ATSApplication.java
        ├── exception/
        ├── model/
        │   ├── User.java
        │   ├── Candidate.java
        │   ├── Recruiter.java
        │   ├── Job.java
        │   └── Application.java
        ├── repository/
        │   ├── CandidateRepository.java
        │   ├── JobRepository.java
        │   └── ApplicationRepository.java
        └── service/
            └── RecruitmentService.java
```

### How to Run

Open the terminal inside the Day12 folder.

**1. Compile the application**

```powershell
$files = Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force out
javac -d out $files
```

**2. Run the application**

```powershell
java -cp out ats.app.ATSApplication
```

### Sample Testing Scenario

1. Register a candidate.
2. View available jobs.
3. Apply for Job ID 101.
4. View candidate applications.
5. Login to the recruiter portal.
6. Search for Application ID 1.
7. Update the application stage to SCREENING.
8. Generate the hiring report for Job ID 101.

### Java Concepts Demonstrated
- Encapsulation and Inheritance
- Abstraction and Method Overriding
- Constructors and Validation
- ArrayList, HashMap, and HashSet
- Exception Handling
- Enum
- Java Streams and Lambda Expressions
- equals() and hashCode()
- Date Handling using LocalDate

### Data Storage
The application uses in-memory collections. Data is available only during the current execution and is not permanently stored.

### Project Status
Core Java implementation and functional testing completed.