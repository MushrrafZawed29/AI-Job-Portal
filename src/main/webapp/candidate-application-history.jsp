
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.Application" %>

<%
    if (session.getAttribute("role") == null ||
        !"RECRUITER".equals(session.getAttribute("role"))) {

        response.sendRedirect("login.jsp");
        return;
    }

    List<Application> applications =
        (List<Application>) request.getAttribute("applications");

    Integer candidateId =
        (Integer) request.getAttribute("candidateId");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Candidate Application History</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 30px;
        }

        .container {
            max-width: 1000px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }

        h2 {
            color: #222;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        th, td {
            padding: 13px;
            border-bottom: 1px solid #ddd;
            text-align: left;
        }

        th {
            background: #263b80;
            color: white;
        }

        tr:hover {
            background: #f5f5f5;
        }

        .empty {
            padding: 20px;
            background: #fff3cd;
            margin-top: 20px;
            border-radius: 5px;
        }

        .back {
            display: inline-block;
            margin-top: 20px;
            text-decoration: none;
            background: #263b80;
            color: white;
            padding: 10px 16px;
            border-radius: 5px;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Candidate Application History</h2>

    <p>
        <strong>Candidate ID:</strong>
        <%= candidateId %>
    </p>

    <% if (applications != null && !applications.isEmpty()) { %>

        <table>

            <tr>
                <th>Application ID</th>
                <th>Job Title</th>
                <th>Company</th>
                <th>Status</th>
                <th>Applied Date</th>
            </tr>

            <% for (Application application : applications) { %>

                <tr>
                    <td><%= application.getApplicationId() %></td>
                    <td><%= application.getJobTitle() %></td>
                    <td><%= application.getCompanyName() %></td>
                    <td><%= application.getApplicationStatus() %></td>
                    <td><%= application.getAppliedAt() %></td>
                </tr>

            <% } %>

        </table>

    <% } else { %>

        <div class="empty">
            No applications found for this candidate's jobs.
        </div>

    <% } %>

    <a href="manage-candidates" class="back">
        Back to Manage Candidates
    </a>

</div>

</body>
</html>
