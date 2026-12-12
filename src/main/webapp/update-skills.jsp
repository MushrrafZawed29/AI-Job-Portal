
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    String userRole = (String) session.getAttribute("userRole");

    if (!"CANDIDATE".equals(userRole)) {
        response.sendRedirect("login.html");
        return;
    }

    String currentSkills = (String) session.getAttribute("candidateSkills");

    if (currentSkills == null) {
        currentSkills = "";
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Update Skills - AI Job Portal</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <header>
        <h2>AI Job Portal</h2>
        <a href="candidate-dashboard.html">Dashboard</a>
    </header>

    <main>
        <h1>Update Your Skills</h1>

        <p>Enter your skills separated by commas.</p>

        <form action="update-skills" method="post">

            <label for="skills">Your Skills:</label>

            <textarea
                id="skills"
                name="skills"
                rows="5"
                maxlength="500"
                required
                placeholder="Java, SQL, HTML, CSS, JavaScript"><%= currentSkills %></textarea>

            <br><br>

            <button type="submit">Update Skills</button>

        </form>

        <p>
            <a href="job-recommendations">View Recommended Jobs</a>
        </p>

    </main>

</body>
</html>
