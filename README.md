# AI Job Portal
### Java Full Stack Web Application

## About the Project

I developed this AI Job Portal as a Java Full Stack project to simplify the job application and recruitment process. The application provides separate portals for candidates and recruiters, allowing both users to manage their activities through a single platform.

Candidates can explore job opportunities, apply for jobs, manage their profiles, and track their applications. Recruiters can publish job openings, manage applicants, and monitor recruitment activities.

## Features

### Candidate Module
- Candidate registration and login.
- Browse available jobs and view job details.
- Apply for job opportunities.
- Prevent duplicate applications.
- Track application status and history.
- Withdraw submitted applications.
- Get job recommendations based on skills.
- Update profile information and skills.
- Change account password.
- View application statistics.

### Recruiter Module
- Recruiter registration and login.
- Dedicated recruiter dashboard.
- Post, edit, and delete job openings.
- Activate or close job postings.
- Manage posted jobs.
- View candidates who applied for jobs.
- Update application status (Shortlisted, Rejected, Interview).
- View candidate application history.
- Track recruitment statistics.
- View job-wise application performance.

## Technologies Used

| Category | Technology |
|---|---|
| Programming Language | Java |
| Frontend | HTML, CSS, JavaScript, JSP |
| Backend | Java Servlets |
| Database | MySQL |
| Database Connectivity | JDBC |
| Build Tool | Apache Maven |
| Server | Apache Tomcat 10.1 |
| IDE | Visual Studio Code |

## Technical Implementation

**Backend Development**
- Implemented application logic using Java Servlets.
- Used DAO and Model classes to organize database operations and application data.
- Used JDBC to connect the application with MySQL.
- Used Maven to manage the project build and WAR packaging.

**Security**
- Implemented PBKDF2-based password hashing.
- Added session-based authentication.
- Implemented role-based access control for Candidate and Recruiter accounts.
- Protected application routes based on user roles.

**Database Management**
- Implemented CRUD operations for job postings.
- Managed candidate and recruiter accounts.
- Stored and tracked job applications.
- Implemented application status management.
- Prevented duplicate job applications.

## Job Recommendation System

Implemented a skill-based recommendation feature that compares candidate skills with the required skills mentioned in job postings.

The matching logic uses case-insensitive skill comparison to identify relevant job opportunities.

*The current recommendation system is rule-based and does not use a trained Machine Learning model.*

## Database

The application uses MySQL with three main tables:

| Table | Description |
|---|---|
| `users` | Stores user details, login credentials, roles, and skills. |
| `jobs` | Stores job postings, recruiter references, job descriptions, and required skills. |
| `applications` | Stores candidate applications, application status, and application dates. |

## Project Setup

### Requirements
- JDK 17 or later
- Apache Maven
- MySQL Server
- Apache Tomcat 10.1 or later

### Clone Repository

```bash
git clone https://github.com/MushrrafZawed29/AI-Job-Portal.git
cd AI-Job-Portal
```

### Database Configuration

1. Start MySQL Server.
2. Create the database `ai_job_portal`.
3. Create the required database tables.
4. Configure the following environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/ai_job_portal
DB_USER=root
DB_PASSWORD=<database_password>
```

### Build and Deployment

Build the project using Maven:

```bash
mvn clean package
```

Copy the generated `jobportal.war` file from the `target` directory to the Tomcat `webapps` directory.

Start the Tomcat server and access the application:

```text
http://localhost:8080/jobportal/
```

## Skills Applied

Java, Object-Oriented Programming, JSP, Servlets, JDBC, MySQL, HTML, CSS, JavaScript, Maven, CRUD Operations, Authentication, Authorization, Session Management, and Full Stack Development.

## Future Enhancements
- Resume upload and management.
- Advanced job search and filtering.
- Machine Learning-based job recommendations.
- Email notifications for application updates.
- Online deployment.

## Project Status

Core application features implemented. GitHub publishing and deployment are in progress.

## Developed By

**Mushrraf Zawed**  
B.Tech, Computer Science and Engineering  
KIIT – Kalinga Institute of Industrial Technology

[GitHub Profile](https://github.com/MushrrafZawed29) | [Project Repository](https://github.com/MushrrafZawed29/AI-Job-Portal)
