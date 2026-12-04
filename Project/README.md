# JFS-12 – Recruitment & Applicant Tracking System

## Project Description

A Recruitment & Applicant Tracking System where companies can post jobs, candidates can apply with resumes, and recruiters can manage applicants through the interview and hiring process.

The application is developed using Java and demonstrates object-oriented programming, collections, exception handling, functional programming, modern Java features, and concurrency.

## User Roles

- **Admin** – Manages recruitment activities and views hiring analytics.
- **Recruiter** – Manages job postings and candidate applications.
- **Interviewer** – Evaluates candidates during interviews.
- **Candidate** – Views available jobs and applies for suitable opportunities.

## Functional Requirements

### FR1 – Create, Publish and Close Jobs

**User Story:**

As a Recruiter, I want to create, publish, and close job postings so that I can manage open positions and stop accepting applications when hiring is complete.

**Story Points:** 3

**Acceptance Criteria:**
- Recruiter can create a job.
- Recruiter can enter job title, description, skills, and experience.
- Recruiter can publish a job.
- Published jobs are visible to candidates.
- Recruiter can close a job.
- Candidates cannot apply to a closed job.

### FR2 – Search Jobs and Apply Once

**User Story:**

As a Candidate, I want to search available jobs and apply to a job once so that I can find suitable opportunities and avoid submitting duplicate applications.

**Story Points:** 5

### FR3 – Move Applications Across Stages

**User Story:**

As a Recruiter, I want to move candidates between application stages so that I can track their progress through the hiring process.

**Story Points:** 5

### FR4 – Schedule Interviews Without Clashes

**User Story:**

As a Recruiter, I want to schedule interviews without interviewer time conflicts so that interviews can be arranged efficiently.

**Story Points:** 8

### FR5 – Submit Interview Scorecard

**User Story:**

As an Interviewer, I want to submit an interview scorecard so that the Recruiter can evaluate the candidate based on my feedback.

**Story Points:** 3

### FR6 – Generate Offer Letter

**User Story:**

As a Recruiter, I want to generate an offer letter for a selected candidate so that I can formally offer the candidate the job.

**Story Points:** 5

### FR7 – Track Application Status

**User Story:**

As a Candidate, I want to track the status of my job application so that I can know the current stage of my application in the hiring process.

**Story Points:** 3

### FR8 – View Hiring Funnel Analytics

**User Story:**

As an Admin, I want to view hiring funnel conversion for each job so that I can understand how candidates progress through the recruitment process.

**Story Points:** 5

## Total Story Points

**37 Story Points**

## Definition of Done

A user story is considered DONE when:

- All acceptance criteria are satisfied.
- Required backend functionality is implemented.
- Required REST API is implemented and tested.
- Input validation is implemented.
- Appropriate error handling is implemented.
- Required tests are completed.
- Code follows project coding standards.
- No critical or blocking bugs remain.
- The feature is demonstrated successfully.
- Changes are committed and pushed to GitHub.

## Day 2 – Language Fundamentals

### Business Constants

The project uses a `Constants` class to store important business rules and avoid magic numbers.

Examples:
- Application stages
- Maximum resume size
- Application limit
- Weekly application sample data

### Weekly Sample Data

| Day | Applications |
|---|---:|
| Monday | 12 |
| Tuesday | 18 |
| Wednesday | 15 |
| Thursday | 22 |
| Friday | 20 |
| Saturday | 25 |
| Sunday | 17 |

### Day 2 Concepts Practiced

- Java primitive data types
- Arrays and 2-D arrays
- Variables and constants
- Operators
- Type casting
- Overflow and `long`
- Ternary operator
- Git fundamentals
- `.gitignore`
- GitHub SSH authentication
- Avoiding magic numbers

## Current Implemented Features

- View available jobs.
- Register candidates.
- View registered candidates.
- Apply for jobs.
- Prevent duplicate applications.
- View applications.
- Move applications across stages.
- Process recruiter review queue.
- Withdraw applications.
- Generate hiring funnel reports.
- Close job postings.
- Track application status.
- Check job availability concurrently using CompletableFuture.
- Use Optional for safe lookup operations.
- Use Java records for immutable application status data.

## Technology and Concepts

- Java 21
- Object-Oriented Programming
- Collections Framework
- Exception Handling
- Functional Interfaces
- Lambda Expressions
- Stream API
- Optional
- Date and Time API
- Concurrency
- ExecutorService
- CompletableFuture
- Records
- Sealed Classes and Interfaces
- Switch Expressions
- Text Blocks
- Git and GitHub

## Project Structure

```text
Project/
│
├── src/
│   └── ats/
│       ├── app/
│       │   └── ATSApplication.java
│       │
│       ├── exception/
│       │   └── InvalidApplicationException.java
│       │
│       ├── model/
│       │   ├── Application.java
│       │   ├── ApplicationStatus.java
│       │   ├── Candidate.java
│       │   ├── Job.java
│       │   ├── Recruiter.java
│       │   └── User.java
│       │
│       └── service/
│           └── RecruitmentService.java
│
└── README.md
```

## Compilation and Execution

Navigate to the Project folder:

```powershell
cd "C:\Users\YOGESWARI\Documents\JavaDay1\Project"
```

Compile all Java source files:

```powershell
Remove-Item -Recurse -Force out -ErrorAction SilentlyContinue

New-Item -ItemType Directory -Name out

$files = Get-ChildItem .\src -Recurse -Filter *.java |
ForEach-Object { $_.FullName }

javac -d out $files
```

Run the application:

```powershell
java -cp out ats.app.ATSApplication
```

## GitHub Repository

[Recruitment & Applicant Tracking System](https://github.com/Yokimurugesan/Recruitment-Applicant-Tracking.git)

## Learning Outcome

This project provides practical experience in developing a Java-based recruitment application while progressively applying core Java concepts, modern Java features, problem-solving, and software development practices.