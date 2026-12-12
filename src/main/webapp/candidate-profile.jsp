
<%@ page import="com.jobportal.model.User" %>

<%
    User user = (User) request.getAttribute("user");

    if (user == null) {
        response.sendRedirect("candidate-dashboard.html");
        return;
    }

    String fullName = user.getFullName() == null ? "" : user.getFullName();
    String email = user.getEmail() == null ? "" : user.getEmail();
    String role = user.getRole() == null ? "" : user.getRole();
    String skills = user.getSkills() == null ? "Not added yet" : user.getSkills();

    fullName = fullName.replace("&", "&amp;").replace("<", "&lt;")
                       .replace(">", "&gt;").replace("\"", "&quot;")
                       .replace("'", "&#39;");

    email = email.replace("&", "&amp;").replace("<", "&lt;")
                 .replace(">", "&gt;").replace("\"", "&quot;")
                 .replace("'", "&#39;");

    role = role.replace("&", "&amp;").replace("<", "&lt;")
               .replace(">", "&gt;").replace("\"", "&quot;")
               .replace("'", "&#39;");

    skills = skills.replace("&", "&amp;").replace("<", "&lt;")
                   .replace(">", "&gt;").replace("\"", "&quot;")
                   .replace("'", "&#39;");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Profile - AI Job Portal</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <header>
        <h2>AI Job Portal</h2>
        <a href="candidate-dashboard.html">Dashboard</a>
    </header>

    <main>
        <h1>My Candidate Profile</h1>

        <section>
            <p><strong>User ID:</strong> <%= user.getUserId() %></p>
            <p><strong>Full Name:</strong> <%= fullName %></p>
            <p><strong>Email:</strong> <%= email %></p>
            <p><strong>Role:</strong> <%= role %></p>
            <p><strong>Skills:</strong> <%= skills %></p>
        </section>

        <p>
            <a href="edit-profile.jsp">Edit My Profile</a>
        </p>

        <p>
            <a href="update-skills.jsp">Update My Skills</a>
        </p>

        <p>
            <a href="candidate-dashboard.html">Back to Dashboard</a>
        </p>
    </main>

</body>
</html>
