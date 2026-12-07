# Job Portal Application

## Project Overview

The **Job Portal Application** is a Spring Boot-based REST API project developed to manage job postings. It allows users to create, retrieve, update, and delete job details.

The application uses Spring Boot for backend development, Spring Data JPA for database operations, and MySQL for storing job information.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- Postman
- Eclipse IDE
- Git and GitHub

## Project Structure

```text
Job_Portal
│
├── src/main/java
│   └── com.vcubejava.Job_Portal
│       │
│       ├── JobPortalApplication.java
│       │
│       ├── controller
│       │   └── JobPortalController.java
│       │
│       ├── model
│       │   └── Jobportal.java
│       │
│       ├── repo
│       │   └── JobPortalRepo.java
│       │
│       └── service
│           ├── JobPortalService.java
│           └── JobportalImpl.java
│
├── src/main/resources
│   └── application.properties
│
├── src/test/java
├── pom.xml
└── README.md
```

## Features

- Create a new job posting.
- Retrieve all available jobs.
- Retrieve job details using job ID.
- Update existing job details.
- Delete a job using job ID.
- Store and manage job information in MySQL.

## Job Details

The application manages the following information:

| Field | Description |
|---|---|
| job_id | Unique job ID |
| job_title | Job title |
| location | Job location |
| salary | Salary offered |
| company_name | Company name |
| job_description | Job description |
| experience | Required experience |
| job_type | Job type |
| skills_required | Required skills |
| posted_date | Job posting date |

## REST API Endpoints

Base URL:

`http://localhost:9999/Jobportal`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/hello` | Welcome message |
| POST | `/` | Create a job |
| GET | `/all` | Retrieve all jobs |
| GET | `/{id}` | Retrieve job by ID |
| PUT | `/{id}` | Update job details |
| DELETE | `/{id}` | Delete job |

## Sample JSON Request

### Create Job – POST

```json
{
  "job_title": "Java Developer",
  "location": "Hyderabad",
  "salary": 450000,
  "company_name": "Infosys",
  "job_description": "Develop Java applications",
  "experience": 2,
  "job_type": "Full Time",
  "skills_required": "Java, Spring Boot, MySQL",
  "posted_date": "2026-12-07"
}
```

### Update Job – PUT

Use the same JSON structure with the updated information.

## Database Configuration

Database: MySQL

Database name: `batch81`

Configure your database connection in `application.properties`:

```properties
spring.application.name=Job_Portal
server.port=9999

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/batch81
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Note:** Replace `YOUR_PASSWORD` with your local MySQL password. Never upload your actual database password to GitHub.

## How to Run the Project

1. Install Java and Eclipse IDE.
2. Install and configure MySQL.
3. Clone or download this repository.
4. Open the project in Eclipse as an existing Maven project.
5. Configure MySQL details in `application.properties`.
6. Update Maven dependencies.
7. Run `JobPortalApplication.java` as a Spring Boot application.
8. The application starts on port `9999`.

## Testing

The REST APIs can be tested using Postman.

1. Start the Spring Boot application.
2. Open Postman.
3. Enter the required API URL.
4. Select the HTTP method.
5. For POST and PUT, select Body → raw → JSON.
6. Send the request and verify the response.

## GitHub Repository

Repository: [Job Portal Using Spring Boot](https://github.com/swarna49/Job_portal_using_springboot)

## Author

**Swarna**

## Conclusion

This project demonstrates the implementation of CRUD operations using Spring Boot, REST APIs, Spring Data JPA, and MySQL. It provides practical experience in developing backend applications and managing database operations.
