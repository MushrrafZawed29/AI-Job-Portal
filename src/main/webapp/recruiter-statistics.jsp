
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.Map" %>

<%
    String contextPath = request.getContextPath();

    if (session == null
            || session.getAttribute("userId") == null
            || !"RECRUITER".equals(session.getAttribute("userRole"))) {

        response.sendRedirect(contextPath + "/login.html");
        return;
    }

    Map<String, Integer> statistics =
        (Map<String, Integer>) request.getAttribute("statistics");

    if (statistics == null) {
        response.sendRedirect(contextPath + "/recruiter-statistics");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Recruiter Application Statistics</title>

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
        }

        h2 {
            text-align: center;
            color: #222;
            margin-bottom: 30px;
        }

        .stats-container {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 20px;
        }

        .stat-card {
            background: white;
            padding: 25px;
            border-radius: 10px;
            text-align: center;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
        }

        .stat-card h3 {
            color: #555;
            margin-top: 0;
        }

        .stat-card h1 {
            color: #2563eb;
            font-size: 38px;
            margin-bottom: 0;
        }

        .total h1 {
            color: #7c3aed;
        }

        .applied h1 {
            color: #2563eb;
        }

        .shortlisted h1 {
            color: #16a34a;
        }

        .rejected h1 {
            color: #dc2626;
        }

        .interview h1 {
            color: #d97706;
        }

        .back {
            display: inline-block;
            margin-top: 30px;
            padding: 12px 20px;
            background: #263b80;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .back:hover {
            background: #1e2f68;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Application Statistics</h2>

    <div class="stats-container">

        <div class="stat-card total">
            <h3>Total Applications</h3>
            <h1><%= statistics.get("TOTAL") %></h1>
        </div>

        <div class="stat-card applied">
            <h3>Applied</h3>
            <h1><%= statistics.get("APPLIED") %></h1>
        </div>

        <div class="stat-card shortlisted">
            <h3>Shortlisted</h3>
            <h1><%= statistics.get("SHORTLISTED") %></h1>
        </div>

        <div class="stat-card rejected">
            <h3>Rejected</h3>
            <h1><%= statistics.get("REJECTED") %></h1>
        </div>

        <div class="stat-card interview">
            <h3>Interview</h3>
            <h1><%= statistics.get("INTERVIEW") %></h1>
        </div>

    </div>

    <a href="<%= contextPath %>/recruiter-dashboard.html" class="back">
        Back to Recruiter Dashboard
    </a>

</div>

</body>
</html>
