
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.Job" %>

<%
    List<Job> jobs = (List<Job>) request.getAttribute("jobs");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Browse Jobs - AI Job Portal</title>
    <link rel="stylesheet" href="css/style.css">

    <style>
        .jobs-container {
            width: 90%;
            max-width: 1100px;
            margin: 40px auto;
        }

        .job-card {
            background: white;
            padding: 22px;
            margin: 20px 0;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }

        .job-card h2 {
            color: #2563eb;
            margin-bottom: 12px;
        }

        .job-card p {
            margin: 8px 0;
        }

        .job-card a {
            display: inline-block;
            margin-top: 12px;
            padding: 10px 18px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
    </style>
</head>

<body>

<header>
    <h2>AI Job Portal</h2>
    <a href="candidate-dashboard.html">Dashboard</a>
</header>

<main class="jobs-container">

    <h1>Available Jobs</h1>
    <p>Explore job opportunities posted by recruiters.</p>

    <%
        if (jobs == null || jobs.isEmpty()) {
    %>

        <h3>No jobs available right now.</h3>

    <%
        } else {

            for (Job job : jobs) {
    %>

        <div class="job-card">

            <h2><%= job.getJobTitle() %></h2>

            <p><strong>Company:</strong>
                <%= job.getCompanyName() %>
            </p>

            <p><strong>Location:</strong>
                <%= job.getLocation() %>
            </p>

            <p><strong>Salary:</strong>
                &#8377;<%= job.getSalary() %>
            </p>

            <p><strong>Description:</strong>
                <%= job.getJobDescription() %>
            </p>

            <p><strong>Required Skills:</strong>
                <%= job.getRequiredSkills() %>
            </p>

            <a href="job-details?jobId=<%= job.getJobId() %>">
                View Details
            </a>

        </div>

    <%
            }
        }
    %>

</main>

</body>
</html>
