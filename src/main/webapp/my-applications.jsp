
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.Application" %>

<%
    List<Application> applications =
        (List<Application>) request.getAttribute("applications");

    if (applications == null) {
        applications = new java.util.ArrayList<>();
    }

    String withdrawn = request.getParameter("withdrawn");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Applications - AI Job Portal</title>

    <link rel="stylesheet" href="css/style.css">

    <style>
        .applications-container {
            width: 90%;
            max-width: 1100px;
            margin: 40px auto;
        }

        .applications-card {
            background: white;
            padding: 25px;
            margin: 20px 0;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }

        .applications-card h2 {
            color: #2563eb;
        }

        .applications-card p {
            margin: 12px 0;
        }

        .status {
            display: inline-block;
            padding: 6px 12px;
            background: #dcfce7;
            color: #166534;
            border-radius: 5px;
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

        .withdraw-button {
            margin-top: 15px;
            padding: 10px 18px;
            background: #dc2626;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        .withdraw-button:hover {
            background: #b91c1c;
        }

        .success-message {
            padding: 12px;
            margin: 15px 0;
            background: #dcfce7;
            color: #166534;
            border-radius: 5px;
        }

        .error-message {
            padding: 12px;
            margin: 15px 0;
            background: #fee2e2;
            color: #991b1b;
            border-radius: 5px;
        }
    </style>

</head>

<body>

<header>
    <h2>AI Job Portal</h2>
    <a href="candidate-dashboard.html">Dashboard</a>
</header>

<main class="applications-container">

    <h1>My Applications</h1>

    <% if ("success".equals(withdrawn)) { %>
        <div class="success-message">
            Your application has been withdrawn successfully.
        </div>
    <% } else if ("failed".equals(withdrawn)) { %>
        <div class="error-message">
            Unable to withdraw application. It may already be processed or withdrawn.
        </div>
    <% } %>

    <p>Total Applications: <%= applications.size() %></p>

    <% if (applications.isEmpty()) { %>

        <div class="empty-message">
            <h3>No Applications Yet</h3>
            <p>You have not applied for any jobs yet.</p>
            <a href="browse-jobs">Browse Jobs</a>
        </div>

    <% } else { %>

        <% for (Application app : applications) { %>

            <div class="applications-card">

                <h2>Application #<%= app.getApplicationId() %></h2>

                <p>
                    <strong>Job ID:</strong>
                    <%= app.getJobId() %>
                </p>

                <p>
                    <strong>Applied Date:</strong>
                    <%= app.getAppliedAt() %>
                </p>

                <p>
                    <strong>Application Status:</strong>
                    <span class="status">
                        <%= app.getApplicationStatus() %>
                    </span>
                </p>

                <% if ("APPLIED".equals(app.getApplicationStatus())) { %>

                    <form action="withdraw-application" method="post"
                          onsubmit="return confirm('Are you sure you want to withdraw this application?');">

                        <input type="hidden"
                               name="applicationId"
                               value="<%= app.getApplicationId() %>">

                        <button type="submit" class="withdraw-button">
                            Withdraw Application
                        </button>

                    </form>

                <% } %>

            </div>

        <% } %>

    <% } %>

    <a href="browse-jobs" class="back-button">
        Browse More Jobs
    </a>

</main>

</body>
</html>
