
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.jobportal.model.Job" %>
<%@ page import="jakarta.servlet.http.HttpServletResponse" %>

<%
    Job job = (Job) request.getAttribute("job");

    if (job == null) {
        response.sendError(
            HttpServletResponse.SC_NOT_FOUND,
            "Job not found."
        );
        return;
    }

    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Job Details - AI Job Portal</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/css/style.css">

    <style>
        .details-container {
            width: 90%;
            max-width: 900px;
            margin: 40px auto;
        }

        .details-card {
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }

        .details-card h1 {
            color: #2563eb;
            margin-bottom: 20px;
        }

        .details-card p {
            margin: 15px 0;
            line-height: 1.6;
        }

        .back-button {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 18px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 15px;
        }

        .apply-form {
            display: inline-block;
            margin-right: 10px;
        }
    </style>
</head>

<body>

<header>
    <h2>AI Job Portal</h2>
    <a href="<%= contextPath %>/candidate-dashboard.html">
        Dashboard
    </a>
</header>

<main class="details-container">

    <div class="details-card">

        <h1><%= job.getJobTitle() %></h1>

        <p><strong>Job ID:</strong>
            <%= job.getJobId() %>
        </p>

        <p><strong>Company:</strong>
            <%= job.getCompanyName() %>
        </p>

        <p><strong>Location:</strong>
            <%= job.getLocation() %>
        </p>

        <p><strong>Salary:</strong>
            &#8377;<%= job.getSalary() %>
        </p>

        <p><strong>Job Description:</strong>
            <%= job.getJobDescription() %>
        </p>

        <p><strong>Required Skills:</strong>
            <%= job.getRequiredSkills() %>
        </p>

        <form action="<%= contextPath %>/apply-job"
              method="post"
              class="apply-form">

            <input type="hidden"
                   name="jobId"
                   value="<%= job.getJobId() %>">

            <button type="submit" class="back-button">
                Apply Now
            </button>

        </form>

        <a href="<%= contextPath %>/browse-jobs"
           class="back-button">
            Back to Jobs
        </a>

    </div>

</main>

</body>
</html>
