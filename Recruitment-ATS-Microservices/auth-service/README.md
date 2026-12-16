
# Auth Service

Authentication microservice for the Recruitment and Applicant Tracking System (ATS).

## Technology Stack

- Java 21
- Spring Boot 4.2.0
- Spring Security
- Spring Data JPA
- PostgreSQL
- Flyway
- JWT (JSON Web Tokens)
- Maven

## Features

- Candidate registration
- BCrypt password hashing
- User login and authentication
- JWT access-token generation
- Secure refresh-token generation
- SHA-256 refresh-token hashing
- Refresh-token rotation
- Refresh-token reuse detection
- Token-family revocation
- Individual refresh-token revocation
- Role-based authorization

## Authentication Endpoints

Base URL: `http://localhost:8081`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register candidate |
| POST | `/api/auth/login` | User login |
| POST | `/api/auth/refresh` | Refresh access token |
| POST | `/api/auth/logout` | Revoke refresh token |
| GET | `/api/auth/me` | Get authenticated user |

## Token Configuration

| Token | Expiration |
|---|---|
| Access Token | 15 minutes |
| Refresh Token | 7 days |

## Database

Database: PostgreSQL

Database name: `auth_db`

Flyway migrations:

- `V1__create_auth_tables.sql`
- `V2__create_refresh_tokens_table.sql`

Refresh tokens are stored in the `refresh_tokens` table as SHA-256 hashes.

## Role-Based Authorization

Supported roles:

- ADMIN
- RECRUITER
- INTERVIEWER
- CANDIDATE

## Configuration

Configure these environment variables before starting the application:

- `DB_PASSWORD`
- `JWT_SECRET`

The JWT secret must be a sufficiently long Base64-encoded key suitable for HMAC signing.

## Run Application

Run `AuthServiceApplication.java` from IntelliJ IDEA.

Application URL:

`http://localhost:8081`

## Security Notes

- Passwords are hashed using BCrypt.
- Access tokens are signed JWTs.
- Refresh tokens are stored as hashes.
- Refresh tokens are rotated after successful renewal.
- Reuse of revoked tokens triggers token-family revocation.
- Logout revokes the refresh token, but existing access tokens remain valid until expiry.

## Project Status

Implementation completed. API testing is pending.
