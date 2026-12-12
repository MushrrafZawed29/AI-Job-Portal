
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.Application" %>

<%
    List<Application> applicants =
        (List<Application>) request.getAttribute("applicants");

    if (applicants == null) {
        applicants = new java.util.ArrayList<>();
    }
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>View Applicants - AI Job Portal</title>

    <link rel="stylesheet" href="css/style.css">

    <style>
        .applicants-container {
            width: 90%;
            max-width: 1100px;
            margin: 40px auto;
        }

        .applicant-card {
            background: white;
            padding: 25px;
            margin: 20px 0;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }

        .applicant-card h2 {
            color: #2563eb;
        }

        .applicant-card p {
            margin: 12px 0;
        }

        .status {
            display: inline-block;
            padding: 6px 12px;
            background: #dcfce7;
            color: #166534;
            border-radius: 5px;
        }

        .status-form {
            margin-top: 20px;
        }

        .status-form select {
            padding: 10px;
            margin-right: 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        .status-form button {
            padding: 10px 18px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        .back-button {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 18px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .empty-message {
            padding: 25px;
            background: #f3f4f6;
            border-radius: 8px;
        }
    </style>

</head>

<body>

<header>
    <h2>AI Job Portal</h2>
    <a href="recruiter-dashboard.html">Dashboard</a>
</header>

<main class="applicants-container">

    <h1>Job Applicants</h1>

    <p>Total Applicants: <%= applicants.size() %></p>

    <% if ("success".equals(request.getParameter("updated"))) { %>
        <p style="color: green;">
            Application status updated successfully!
        </p>
    <% } %>

    <% if (applicants.isEmpty()) { %>

        <div class="empty-message">
            <h3>No Applicants Yet</h3>
            <p>No candidates have applied for your jobs yet.</p>
        </div>

    <% } else { %>

        <% for (Application app : applicants) { %>

            <div class="applicant-card">

                <h2>Application #<%= app.getApplicationId() %></h2>

                <p>
                    <strong>Job ID:</strong>
                    <%= app.getJobId() %>
                </p>

                <p>
                    <strong>Candidate ID:</strong>
                    <%= app.getCandidateId() %>
                </p>

                <p>
                    <strong>Applied Date:</strong>
                    <%= app.getAppliedAt() %>
                </p>

                <p>
                    <strong>Current Status:</strong>
                    <span class="status">
                        <%= app.getApplicationStatus() %>
                    </span>
                </p>

                <form action="update-application-status"
                      method="post"
                      class="status-form">

                    <input type="hidden"
                           name="applicationId"
                           value="<%= app.getApplicationId() %>">

                    <label for="status-<%= app.getApplicationId() %>">
                        Update Status:
                    </label>

                    <select
                        id="status-<%= app.getApplicationId() %>"
                        name="status"
                        required>

                        <option value="SHORTLISTED">Shortlisted</option>
                        <option value="REJECTED">Rejected</option>
                        <option value="INTERVIEW">Interview</option>

                    </select>

                    <button type="submit">
                        Update Status
                    </button>

                </form>

            </div>

        <% } %>

    <% } %>

    <a href="recruiter-dashboard.html" class="back-button">
        Back to Dashboard
    </a>

</main>

</body>
</html>
