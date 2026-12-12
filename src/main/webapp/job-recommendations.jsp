
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.Job" %>

<%
    if (session.getAttribute("userRole") == null
            || !"CANDIDATE".equals(session.getAttribute("userRole"))) {
        response.sendError(403, "Access denied.");
        return;
    }

    List<Job> recommendedJobs =
        (List<Job>) request.getAttribute("recommendedJobs");

    String candidateSkills =
        (String) session.getAttribute("candidateSkills");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Recommended Jobs</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 30px;
        }

        .container {
            max-width: 900px;
            margin: auto;
        }

        .job-card {
            background: white;
            padding: 20px;
            margin-bottom: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 8px #ddd;
        }

        h1 {
            color: #1e293b;
        }

        .skills {
            color: #2563eb;
        }

        a {
            color: #2563eb;
            text-decoration: none;
        }

        .button {
            display: inline-block;
            background: #2563eb;
            color: white;
            padding: 10px 16px;
            border-radius: 5px;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Recommended Jobs For You</h1>

    <p>
        Your Skills:
        <strong class="skills">
            <%= candidateSkills == null ? "Not available" : candidateSkills %>
        </strong>
    </p>

    <hr>

    <%
        if (recommendedJobs == null || recommendedJobs.isEmpty()) {
    %>

        <h3>No matching jobs found.</h3>
        <p>Try updating your skills or check again later.</p>

    <%
        } else {

            for (Job job : recommendedJobs) {
    %>

        <div class="job-card">

            <h2><%= job.getJobTitle() %></h2>

            <p>
                <strong>Company:</strong>
                <%= job.getCompanyName() %>
            </p>

            <p>
                <strong>Location:</strong>
                <%= job.getLocation() %>
            </p>

            <p>
                <strong>Salary:</strong>
                ₹<%= job.getSalary() %>
            </p>

            <p>
                <strong>Required Skills:</strong>
                <%= job.getRequiredSkills() %>
            </p>

            <a class="button"
               href="job-details?jobId=<%= job.getJobId() %>">
                View Details
            </a>

        </div>

    <%
            }
        }
    %>

    <p>
        <a href="candidate-dashboard.html">Back to Dashboard</a>
    </p>

</div>

</body>
</html>
