
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>

<%
    List<Map<String, Object>> jobStatistics =
        (List<Map<String, Object>>) request.getAttribute("jobStatistics");

    if (jobStatistics == null) {
        response.sendRedirect("job-performance");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Job Performance - AI Job Portal</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <header>
        <h2>AI Job Portal</h2>
        <a href="recruiter-dashboard.html">Dashboard</a>
    </header>

    <main>
        <h1>Job Performance Statistics</h1>

        <p>Application performance for each job posted by you.</p>

        <% if (jobStatistics.isEmpty()) { %>

            <p>You have not posted any jobs yet.</p>

        <% } else { %>

            <table border="1" cellpadding="10" cellspacing="0">

                <thead>
                    <tr>
                        <th>Job ID</th>
                        <th>Job Title</th>
                        <th>Company</th>
                        <th>Total Applications</th>
                        <th>Shortlisted</th>
                        <th>Rejected</th>
                        <th>Interview</th>
                    </tr>
                </thead>

                <tbody>

                    <% for (Map<String, Object> stats : jobStatistics) { %>

                        <tr>
                            <td><%= stats.get("jobId") %></td>
                            <td><%= stats.get("jobTitle") %></td>
                            <td><%= stats.get("companyName") %></td>
                            <td><%= stats.get("totalApplications") %></td>
                            <td><%= stats.get("shortlisted") %></td>
                            <td><%= stats.get("rejected") %></td>
                            <td><%= stats.get("interview") %></td>
                        </tr>

                    <% } %>

                </tbody>

            </table>

        <% } %>

        <br>

        <a href="recruiter-dashboard.html">Back to Dashboard</a>

    </main>

</body>
</html>
