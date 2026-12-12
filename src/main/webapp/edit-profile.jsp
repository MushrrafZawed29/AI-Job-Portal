
<%@ page import="com.jobportal.model.User" %>
<%@ page import="com.jobportal.dao.UserDAO" %>
<%@ page import="jakarta.servlet.http.HttpServletResponse" %>

<%
    if (session.getAttribute("userRole") == null ||
        !"CANDIDATE".equals(session.getAttribute("userRole"))) {

        response.sendError(HttpServletResponse.SC_FORBIDDEN);
        return;
    }

    Object userIdObject = session.getAttribute("userId");

    if (!(userIdObject instanceof Integer)) {
        response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
        return;
    }

    UserDAO userDAO = new UserDAO();
    int userId = (Integer) userIdObject;

    User user = userDAO.getUserById(userId);

    if (user == null) {
        response.sendRedirect("candidate-dashboard.html");
        return;
    }

    String fullName = user.getFullName() == null ? "" : user.getFullName();
    String skills = user.getSkills() == null ? "" : user.getSkills();

    fullName = fullName.replace("&", "&amp;").replace("<", "&lt;")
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
    <title>Edit Profile - AI Job Portal</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <header>
        <h2>AI Job Portal</h2>
        <a href="candidate-dashboard.html">Dashboard</a>
    </header>

    <main>
        <h1>Edit My Profile</h1>

        <form action="update-candidate-profile" method="post">

            <label>Full Name</label>
            <input type="text"
                   name="fullName"
                   value="<%= fullName %>"
                   maxlength="100"
                   required>

            <br><br>

            <label>Skills (comma separated)</label>
            <textarea name="skills"
                      maxlength="500"
                      required><%= skills %></textarea>

            <br><br>

            <button type="submit">Save Changes</button>

        </form>

        <p><a href="candidate-profile">Cancel</a></p>

        <%
            String error = request.getParameter("error");

            if ("empty".equals(error)) {
                out.print("<p>Please fill in all fields.</p>");
            } else if ("length".equals(error)) {
                out.print("<p>Name or skills exceed the allowed length.</p>");
            } else if ("failed".equals(error)) {
                out.print("<p>Profile update failed. Please try again.</p>");
            }
        %>

    </main>

</body>
</html>
