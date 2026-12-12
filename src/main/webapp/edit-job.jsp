
<%@ page import="com.jobportal.model.Job" %>

<%
    Job job = (Job) request.getAttribute("job");

    if (job == null) {
        response.sendRedirect("manage-jobs");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Job - AI Job Portal</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<header>
    <h2>AI Job Portal</h2>
    <a href="recruiter-dashboard.html">Dashboard</a>
</header>

<main>

    <h1>Edit Job Details</h1>

    <form action="update-job" method="post">

        <input type="hidden"
               name="jobId"
               value="<%= job.getJobId() %>">

        <label>Job Title</label>
        <input type="text"
               name="jobTitle"
               value="<%= job.getJobTitle() %>"
               required>

        <br><br>

        <label>Company Name</label>
        <input type="text"
               name="companyName"
               value="<%= job.getCompanyName() %>"
               required>

        <br><br>

        <label>Location</label>
        <input type="text"
               name="location"
               value="<%= job.getLocation() %>"
               required>

        <br><br>

        <label>Salary</label>
        <input type="number"
               name="salary"
               value="<%= job.getSalary() %>"
               min="0"
               step="0.01"
               required>

        <br><br>

        <label>Job Description</label>
        <textarea name="jobDescription"
                  rows="5"
                  required><%= job.getJobDescription() %></textarea>

        <br><br>

        <label>Required Skills</label>
        <textarea name="requiredSkills"
                  rows="3"
                  required><%= job.getRequiredSkills() %></textarea>

        <br><br>

        <button type="submit">Update Job</button>

    </form>

    <br>

    <a href="manage-jobs">Back to Manage Jobs</a>

</main>

</body>
</html>
