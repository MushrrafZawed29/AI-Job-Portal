
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.User" %>

<%
    String contextPath = request.getContextPath();

    if (session == null
            || session.getAttribute("userId") == null
            || !"RECRUITER".equals(session.getAttribute("userRole"))) {

        response.sendRedirect(contextPath + "/login.html");
        return;
    }

    List<User> candidates =
        (List<User>) request.getAttribute("candidates");

    String keyword = (String) request.getAttribute("keyword");

    if (keyword == null) {
        keyword = "";
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Candidates - AI Job Portal</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 30px;
        }

        h2 {
            text-align: center;
            color: #222;
        }

        .container {
            max-width: 1100px;
            margin: auto;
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
            font-size: 15px;
        }

        .search-form button {
            padding: 12px 22px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        .clear {
            padding: 12px 18px;
            background: #6b7280;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .candidate-card {
            background: white;
            padding: 20px;
            margin: 15px 0;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
        }

        .candidate-card h3 {
            color: #2563eb;
            margin-top: 0;
        }

        .candidate-card p {
            margin: 8px 0;
            color: #444;
        }

        .history-btn {
            display: inline-block;
            margin-top: 12px;
            padding: 10px 16px;
            background: #16a34a;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .history-btn:hover {
            background: #15803d;
        }

        .back {
            display: inline-block;
            margin-top: 20px;
            text-decoration: none;
            color: #2563eb;
        }

        .empty {
            text-align: center;
            background: white;
            padding: 25px;
            border-radius: 8px;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Manage Candidates</h2>

    <form action="<%= contextPath %>/manage-candidates"
          method="get" class="search-form">

        <input
            type="text"
            name="keyword"
            placeholder="Search by candidate name or skills..."
            value="<%= keyword.replace("&", "&amp;")
                              .replace("\"", "&quot;")
                              .replace("<", "&lt;")
                              .replace(">", "&gt;") %>"
        >

        <button type="submit">Search</button>

        <a href="<%= contextPath %>/manage-candidates"
           class="clear">Clear</a>

    </form>

    <% if (candidates == null || candidates.isEmpty()) { %>

        <div class="empty">
            <p>
                <%= keyword.isEmpty()
                    ? "No candidates registered yet."
                    : "No candidates found matching your search." %>
            </p>
        </div>

    <% } else { %>

        <p>Total Candidates Found: <%= candidates.size() %></p>

        <% for (User candidate : candidates) { %>

            <div class="candidate-card">

                <h3><%= candidate.getFullName() %></h3>

                <p>
                    <strong>Candidate ID:</strong>
                    <%= candidate.getUserId() %>
                </p>

                <p>
                    <strong>Email:</strong>
                    <%= candidate.getEmail() %>
                </p>

                <p>
                    <strong>Skills:</strong>
                    <%= candidate.getSkills() == null
                        || candidate.getSkills().isBlank()
                        ? "Not provided"
                        : candidate.getSkills() %>
                </p>

                <a
                    href="<%= contextPath %>/candidate-application-history?candidateId=<%= candidate.getUserId() %>"
                    class="history-btn">
                    View Application History
                </a>

            </div>

        <% } %>

    <% } %>

    <a href="<%= contextPath %>/recruiter-dashboard.html"
       class="back">
        Back to Recruiter Dashboard
    </a>

</div>

</body>
</html>
