
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.Job" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Jobs - AI Job Portal</title>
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
            margin-bottom: 10px;
            color: #2563eb;
        }

        .job-card p {
            margin: 8px 0;
        }

        .back-link {
            display: inline-block;
            margin-top: 20px;
        }

        .status {
            font-weight: bold;
        }

        .active {
            color: green;
        }

        .closed {
            color: red;
        }

        .status-btn {
            padding: 9px 16px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            color: white;
            margin-top: 10px;
        }

        .close-btn {
            background: #dc2626;
        }

        .activate-btn {
            background: #16a34a;
        }

        .edit-btn {
            display: inline-block;
            padding: 9px 16px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            margin-top: 10px;
        }

        .delete-btn {
            padding: 9px 16px;
            background: #b91c1c;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            margin-top: 10px;
        }
    </style>
</head>

<body>

<header>
    <h2>AI Job Portal</h2>
    <a href="recruiter-dashboard.html">Dashboard</a>
</header>

<main class="jobs-container">

    <h1>Manage Job Listings</h1>
    <p>View all jobs posted from your recruiter account.</p>

    <%
        String deleted = request.getParameter("deleted");

        if ("success".equals(deleted)) {
    %>
        <p style="color: green;">
            Job deleted successfully.
        </p>
    <%
        } else if ("failed".equals(deleted)) {
    %>
        <p style="color: red;">
            Unable to delete job.
        </p>
    <%
        }
    %>

    <%
        List<Job> jobs = (List<Job>) request.getAttribute("jobs");

        if (jobs == null || jobs.isEmpty()) {
    %>

        <h3>No jobs posted yet.</h3>
        <p>Start by posting your first job.</p>

    <%
        } else {
            for (Job job : jobs) {
                String status = job.getJobStatus();
    %>

        <div class="job-card">

            <h2><%= job.getJobTitle() %></h2>

            <p><strong>Job ID:</strong> <%= job.getJobId() %></p>

            <p><strong>Company:</strong> <%= job.getCompanyName() %></p>

            <p><strong>Location:</strong> <%= job.getLocation() %></p>

            <p><strong>Salary:</strong> ₹<%= job.getSalary() %></p>

            <p><strong>Description:</strong>
                <%= job.getJobDescription() %>
            </p>

            <p><strong>Required Skills:</strong>
                <%= job.getRequiredSkills() %>
            </p>

            <p>
                <strong>Job Status:</strong>
                <span class="status <%= "ACTIVE".equals(status) ? "active" : "closed" %>">
                    <%= status %>
                </span>
            </p>

            <a class="edit-btn"
               href="edit-job?jobId=<%= job.getJobId() %>">
                Edit Job
            </a>

            <form action="update-job-status" method="post">

                <input type="hidden"
                       name="jobId"
                       value="<%= job.getJobId() %>">

                <input type="hidden"
                       name="jobStatus"
                       value="<%= "ACTIVE".equals(status) ? "CLOSED" : "ACTIVE" %>">

                <button type="submit"
                        class="status-btn <%= "ACTIVE".equals(status) ? "close-btn" : "activate-btn" %>">

                    <%= "ACTIVE".equals(status) ? "Close Job" : "Activate Job" %>

                </button>

            </form>

            <form action="delete-job"
                  method="post"
                  onsubmit="return confirm('Are you sure you want to delete this job?');">

                <input type="hidden"
                       name="jobId"
                       value="<%= job.getJobId() %>">

                <button type="submit" class="delete-btn">
                    Delete Job
                </button>

            </form>

        </div>

    <%
            }
        }
    %>

    <a class="back-link" href="post-job.html">Post Another Job</a>

    <br>

    <a class="back-link" href="recruiter-dashboard.html">
        Back to Dashboard
    </a>

</main>

</body>
</html>
