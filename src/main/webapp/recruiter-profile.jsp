
<%@ page import="com.jobportal.model.User" %>

<%
    User user = (User) request.getAttribute("user");

    if (user == null) {
        response.sendRedirect("recruiter-dashboard.html");
        return;
    }

    String fullName = user.getFullName() == null ? "" : user.getFullName();
    String email = user.getEmail() == null ? "" : user.getEmail();
    String role = user.getRole() == null ? "" : user.getRole();

    fullName = fullName.replace("&", "&amp;").replace("<", "&lt;")
                       .replace(">", "&gt;").replace("\"", "&quot;")
                       .replace("'", "&#39;");

    email = email.replace("&", "&amp;").replace("<", "&lt;")
                 .replace(">", "&gt;").replace("\"", "&quot;")
                 .replace("'", "&#39;");

    role = role.replace("&", "&amp;").replace("<", "&lt;")
               .replace(">", "&gt;").replace("\"", "&quot;")
               .replace("'", "&#39;");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Recruiter Profile - AI Job Portal</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <header>
        <h2>AI Job Portal</h2>
        <a href="recruiter-dashboard.html">Dashboard</a>
    </header>

    <main>
        <h1>My Recruiter Profile</h1>

        <section>
            <p><strong>Recruiter ID:</strong> <%= user.getUserId() %></p>
            <p><strong>Full Name:</strong> <%= fullName %></p>
            <p><strong>Email:</strong> <%= email %></p>
            <p><strong>Role:</strong> <%= role %></p>
        </section>

        <p>
            <a href="recruiter-dashboard.html">Back to Dashboard</a>
        </p>

    </main>

</body>
</html>
