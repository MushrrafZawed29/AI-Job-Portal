
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.Map" %>

<%
    Map<String, Integer> statistics =
        (Map<String, Integer>) request.getAttribute("statistics");

    if (statistics == null) {
        response.sendRedirect("candidate-success-rate");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Application Success Rate - AI Job Portal</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <header>
        <h2>AI Job Portal</h2>
        <a href="candidate-dashboard.html">Dashboard</a>
    </header>

    <main>

        <h1>My Application Success Rate</h1>

        <section>
            <h2>Application Overview</h2>

            <p>
                Total Applications:
                <strong><%= statistics.get("TOTAL") %></strong>
            </p>

            <p>
                Applied:
                <strong><%= statistics.get("APPLIED") %></strong>
            </p>

            <p>
                Shortlisted:
                <strong><%= statistics.get("SHORTLISTED") %></strong>
            </p>

            <p>
                Interview Calls:
                <strong><%= statistics.get("INTERVIEW") %></strong>
            </p>

            <p>
                Rejected:
                <strong><%= statistics.get("REJECTED") %></strong>
            </p>

        </section>

        <section>
            <h2>Success Rate</h2>

            <h1>
                <%= statistics.get("SUCCESS_RATE") %>%
            </h1>

            <p>
                Success Rate =
                (Shortlisted + Interview) / Total Applications × 100
            </p>

        </section>

        <% if (statistics.get("TOTAL") == 0) { %>

            <p>You have not applied for any jobs yet.</p>

        <% } %>

        <br>

        <a href="my-applications">View My Applications</a>

        <br><br>

        <a href="candidate-dashboard.html">Back to Dashboard</a>

    </main>

</body>
</html>
