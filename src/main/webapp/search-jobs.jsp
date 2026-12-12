
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.Job" %>

<%
    List<Job> jobs = (List<Job>) request.getAttribute("jobs");

    if (jobs == null) {
        jobs = new java.util.ArrayList<>();
    }

    String keyword = (String) request.getAttribute("keyword");

    if (keyword == null) {
        keyword = "";
    }
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Search Jobs - AI Job Portal</title>

    <link rel="stylesheet" href="css/style.css">

    <style>
        .search-container {
            width: 90%;
            max-width: 1100px;
            margin: 40px auto;
        }

        .search-form {
            display: flex;
            gap: 10px;
            margin: 25px 0;
        }

        .search-form input {
            flex: 1;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        .search-form button {
            padding: 12px 22px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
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
        }

        .job-card p {
            margin: 10px 0;
        }

        .view-button {
            display: inline-block;
            padding: 9px 16px;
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

        .back-button {
            display: inline-block;
            margin-top: 20px;
        }
    </style>

</head>

<body>

<header>
    <h2>AI Job Portal</h2>
    <a href="candidate-dashboard.html">Dashboard</a>
</header>

<main class="search-container">

    <h1>Search Jobs</h1>

    <form action="search-jobs" method="get" class="search-form">

        <input
            type="text"
            name="keyword"
            value="<%= keyword.replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;").replace(">", "&gt;") %>"
            placeholder="Search by job title, company, location or skills">

        <button type="submit">Search</button>

    </form>

    <h3>
        Search Results: <%= jobs.size() %>
    </h3>

    <% if (jobs.isEmpty()) { %>

        <div class="empty-message">
            <h3>No Jobs Found</h3>
            <p>Try searching with another keyword.</p>
        </div>

    <% } else { %>

        <% for (Job job : jobs) { %>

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

                <a href="job-details?id=<%= job.getJobId() %>"
                   class="view-button">
                    View Details
                </a>

            </div>

        <% } %>

    <% } %>

    <a href="candidate-dashboard.html" class="back-button">
        Back to Dashboard
    </a>

</main>

</body>
</html>
