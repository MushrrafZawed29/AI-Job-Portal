# AI Job Portal

An AI-powered Job Portal developed using **Java, JSP, Servlets, JDBC, MySQL, HTML, CSS, and JavaScript**. The application provides dedicated functionalities for Candidates and Recruiters, including job management, application tracking, resume uploads, skill-based job recommendations, and AI-powered resume analysis using Google Gemini.

## Screenshots

### Homepage
![Homepage](https://raw.githubusercontent.com/MushrrafZawed29/AI-Job-Portal/main/screenshots/HOMEPAGE.png)

### Candidate – Available Jobs
![Available Jobs](https://raw.githubusercontent.com/MushrrafZawed29/AI-Job-Portal/main/screenshots/Available%20jobs.png)

### Recruiter Dashboard
![Recruiter Dashboard](https://raw.githubusercontent.com/MushrrafZawed29/AI-Job-Portal/main/screenshots/RecruiterDashboard.png)

### AI Resume Analysis
![AI Resume Analysis](https://raw.githubusercontent.com/MushrrafZawed29/AI-Job-Portal/main/screenshots/AnalyzeResumeResult1.png)

### Job Applicants
![Job Applicants](https://raw.githubusercontent.com/MushrrafZawed29/AI-Job-Portal/main/screenshots/Job%20Applicants.png)

[View all screenshots](docs/SCREENSHOTS.md)

---

## Features

### Candidate Features
- Candidate registration and secure login.
- PBKDF2-based password hashing.
- Candidate profile management and skills update.
- Resume upload with PDF, DOC, and DOCX support.
- Browse and search available job listings.
- View detailed job descriptions and required skills.
- Apply for jobs with duplicate application prevention.
- Track application status and withdraw applications.
- View application statistics and success rate.
- Receive skill-based job recommendations.
- AI-powered resume analysis for selected jobs.

### Recruiter Features
- Recruiter registration and secure login.
- Dedicated Recruiter dashboard.
- Post, edit, and delete job listings.
- Activate or close job postings.
- Manage published job listings.
- View applicants for posted jobs.
- Review candidate application history.
- Update application status: Shortlisted, Rejected, or Interview.
- View application statistics and job performance.

### AI-Powered Features
- Resume text extraction using Apache Tika.
- Google Gemini API integration for resume and job-description analysis.
- Qualitative resume assessment based on the selected job.
- Rule-based skill matching for job recommendations.

---

## Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java |
| Backend | JSP, Servlets, JDBC |
| Frontend | HTML, CSS, JavaScript |
| Database | MySQL 8.0 |
| AI Integration | Google Gemini API |
| AI Model | gemini-3.5-flash-lite |
| Resume Processing | Apache Tika |
| JSON Processing | Jackson Databind |
| Server | Apache Tomcat 10.1 |
| Build Tool | Apache Maven |
| Version Control | Git, GitHub |

---

## Architecture

The application uses a layered organization with separate responsibilities:

- **Model:** Represents entities such as User, Job, and Application.
- **DAO:** Handles database operations through JDBC.
- **Servlets:** Handle HTTP requests, validation, application workflows, and business logic.
- **JSP:** Renders dynamic application pages.
- **Utility:** Provides database connectivity, password hashing, resume text extraction, and Gemini API integration.

---

## Project Structure

```text
AI-Job-Portal/
│
├── database/
│   └── schema.sql
│
├── docs/
│   └── SCREENSHOTS.md
│
├── screenshots/
│   ├── HOMEPAGE.png
│   ├── Available jobs.png
│   ├── RecruiterDashboard.png
│   ├── AnalyzeResumeResult1.png
│   └── ...
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/jobportal/
│       │       ├── dao/
│       │       ├── model/
│       │       ├── servlet/
│       │       └── util/
│       │
│       └── webapp/
│           ├── css/
│           ├── js/
│           ├── WEB-INF/
│           └── JSP and HTML pages
│
├── pom.xml
├── LICENSE
└── README.md
```

---

## Installation and Setup

### Prerequisites

- JDK 17 or later
- Apache Maven
- MySQL Server 8.0
- Apache Tomcat 10.1
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/MushrrafZawed29/AI-Job-Portal.git
cd AI-Job-Portal
```

### 2. Create the Database

The project includes a database schema file that creates the database and required tables.

Run this command from the project root:

```bash
mysql -u root -p < database/schema.sql
```

### 3. Configure Database Connection

Set the following environment variables:

| Variable | Example |
|---|---|
| DB_URL | jdbc:mysql://localhost:3306/ai_job_portal |
| DB_USER | root |
| DB_PASSWORD | Your MySQL password |

The application reads these values through `DBConnection.java`.

### 4. Configure Gemini API

Generate an API key through Google AI Studio.

Set the environment variable:

```text
GEMINI_API_KEY=your_api_key
```

Keep your API key private. Never commit it to GitHub.

**Tomcat Environment Configuration:** Set all four variables (`DB_URL`, `DB_USER`, `DB_PASSWORD`, and `GEMINI_API_KEY`) where the Tomcat process can read them, for example in `bin/setenv.sh` (Linux/macOS) or `bin\setenv.bat` (Windows), then restart Tomcat.

In those files, use `export NAME=value` on Linux/macOS and `set NAME=value` on Windows.

### 5. Build the Application

Run:

```bash
mvn clean package
```

The generated WAR file will be available in the `target/` directory.

### 6. Deploy on Apache Tomcat

Copy the generated WAR file into the Tomcat `webapps` directory and name it:

```text
jobportal.war
```

If Maven generates a differently named WAR file, rename it to `jobportal.war` before deployment.

Start Apache Tomcat and open:

```text
http://localhost:8080/jobportal/
```

---

## Security and Data Privacy

- Passwords are hashed using PBKDF2.
- PreparedStatements are used for database operations.
- Session-based authentication and role-based access control protect application workflows.
- Database credentials and Gemini API keys are configured through environment variables.
- Resume uploads have a 5 MB size restriction and file extension validation.
- Uploaded resumes are stored outside the web application directory.

**AI Data Privacy:** Resume text and selected job information are sent to the Google Gemini API for analysis. Users should avoid submitting confidential documents unless they are comfortable sharing their contents with the external AI service.

---

## Technical Decisions

**Skill-Based Recommendations:** Recommendations use rule-based matching between candidate and job skills, which is simple and easy to explain.

**AI Resume Assessment:** Google Gemini API provides qualitative feedback by analyzing resume content against the selected job description.

**API Reliability:** The Gemini integration includes retry handling for temporary service-unavailable responses and response validation.

**Application Security:** Candidate and Recruiter workflows use role-based access checks, while database queries verify ownership for relevant operations.

---

## Future Enhancements

- Advanced job recommendation algorithms.
- Email notifications for application updates.
- Improved resume parsing and structured skill extraction.
- Candidate-Recruiter messaging.
- Cloud deployment.
- Automated testing and CI/CD integration.

---

## Author

**Mushrraf Zawed**

B.Tech – Computer Science and Engineering  
Kalinga Institute of Industrial Technology (KIIT)

- GitHub: [MushrrafZawed29](https://github.com/MushrrafZawed29)
- Project Repository: [AI Job Portal](https://github.com/MushrrafZawed29/AI-Job-Portal)

---

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE).
