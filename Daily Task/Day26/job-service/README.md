# Job Service – Recruitment ATS Microservices

## 1. Overview
Job Service is a Spring Boot microservice developed as part of the Recruitment and Applicant Tracking System (ATS).

It manages job postings and provides REST APIs to create, retrieve, update, and delete job records.

## 2. Technologies Used
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- PostgreSQL
- Maven
- REST API

## 3. Database Configuration
- Database: ats_job_db
- Database user: job_service_user
- Database: PostgreSQL

Credentials are configured using environment variables and are not stored in this repository.

## 4. Project Structure

src/main/java/com/ats/job_service/
- controller/       - REST API endpoints
- entity/           - Job entity
- repository/       - Database operations
- service/          - Business logic
- exception/        - Custom exception handling
- JobServiceApplication.java

src/main/resources/
- application.yml
- application-dev.yml
- application-prod.yml

## 5. Job API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/jobs | Create a job |
| GET | /api/jobs | Retrieve all jobs |
| GET | /api/jobs/{id} | Retrieve a job by ID |
| PUT | /api/jobs/{id} | Update a job |
| DELETE | /api/jobs/{id} | Delete a job |

## 6. Job Details
The Job entity contains:
- id
- title
- description
- location
- employmentType
- salaryMin
- salaryMax
- status
- createdAt
- updatedAt

## 7. Exception Handling
- JobNotFoundException handles missing job records.
- GlobalExceptionHandler handles JobNotFoundException.
- Missing job records are configured to return HTTP 404 Not Found.

## 8. Build
Run the following command:

mvn clean compile

Build result: BUILD SUCCESS

## 9. Run Application

Set the development profile and database credentials:

$env:SPRING_PROFILES_ACTIVE = "dev"
$env:DB_USERNAME = "job_service_user"
$env:DB_PASSWORD = Read-Host "Enter PostgreSQL password"

Run:

.\mvnw.cmd spring-boot:run

Application URL: http://localhost:8080

## 10. Conclusion
The Job Service provides CRUD functionality through REST APIs and uses PostgreSQL for persistent storage. It is one of the microservices in the Recruitment ATS project.