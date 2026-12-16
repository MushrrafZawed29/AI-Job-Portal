
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.jobportal.model.Job" %>
<%@ page import="java.util.regex.Pattern" %>

<%!
    private String escapeHtml(String text) {

        if (text == null) {
            return "";
        }

        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private String formatInlineMarkdown(String text) {

        String escaped = escapeHtml(text);

        Pattern boldPattern =
                Pattern.compile("\\*\\*(.+?)\\*\\*");

        java.util.regex.Matcher matcher =
                boldPattern.matcher(escaped);

        return matcher.replaceAll("<strong>$1</strong>");
    }

    private String renderMarkdown(String markdown) {

        StringBuilder html = new StringBuilder();

        if (markdown == null || markdown.isBlank()) {
            return "<p>No assessment available.</p>";
        }

        String[] lines = markdown.split("\\R");

        boolean listOpen = false;

        for (String originalLine : lines) {

            String line = originalLine.trim();

            // Remove accidental backslashes before Markdown markers
            line = line.replaceFirst("^\\\\(?=[#*\\-])", "");

            if (line.isEmpty()) {

                if (listOpen) {
                    html.append("</ul>");
                    listOpen = false;
                }

                continue;
            }

            // Horizontal separator
            if (line.matches("[-*_]{3,}")) {

                if (listOpen) {
                    html.append("</ul>");
                    listOpen = false;
                }

                html.append("<hr>");
                continue;
            }

            // Headings
            if (line.startsWith("### ")) {

                if (listOpen) {
                    html.append("</ul>");
                    listOpen = false;
                }

                html.append("<h3>")
                    .append(formatInlineMarkdown(line.substring(4)))
                    .append("</h3>");

                continue;
            }

            if (line.startsWith("## ")) {

                if (listOpen) {
                    html.append("</ul>");
                    listOpen = false;
                }

                html.append("<h2>")
                    .append(formatInlineMarkdown(line.substring(3)))
                    .append("</h2>");

                continue;
            }

            if (line.startsWith("# ")) {

                if (listOpen) {
                    html.append("</ul>");
                    listOpen = false;
                }

                html.append("<h2>")
                    .append(formatInlineMarkdown(line.substring(2)))
                    .append("</h2>");

                continue;
            }

            // Bullet points
            if (line.startsWith("* ") || line.startsWith("- ")) {

                if (!listOpen) {
                    html.append("<ul>");
                    listOpen = true;
                }

                html.append("<li>")
                    .append(formatInlineMarkdown(line.substring(2)))
                    .append("</li>");

                continue;
            }

            // Numbered points
            if (line.matches("^\\d+\\.\\s+.*")) {

                if (listOpen) {
                    html.append("</ul>");
                    listOpen = false;
                }

                String content =
                        line.replaceFirst("^\\d+\\.\\s+", "");

                html.append("<p class=\"numbered-point\">")
                    .append(formatInlineMarkdown(content))
                    .append("</p>");

                continue;
            }

            // Normal paragraph
            if (listOpen) {
                html.append("</ul>");
                listOpen = false;
            }

            html.append("<p>")
                .append(formatInlineMarkdown(line))
                .append("</p>");
        }

        if (listOpen) {
            html.append("</ul>");
        }

        return html.toString();
    }
%>

<%
    Job job = (Job) request.getAttribute("job");

    String aiAssessment =
            (String) request.getAttribute("aiAssessment");

    if (job == null || aiAssessment == null) {

        response.sendError(
            400,
            "AI analysis result is not available."
        );

        return;
    }

    String contextPath = request.getContextPath();

    String formattedAssessment =
            renderMarkdown(aiAssessment);
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>AI Resume Analysis - AI Job Portal</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/css/style.css">

    <style>

        .result-container {
            width: 90%;
            max-width: 950px;
            margin: 40px auto;
        }

        .result-card {
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.08);
        }

        .result-card h1 {
            color: #2563eb;
            margin-bottom: 25px;
        }

        .job-info {
            background: #f3f4f6;
            padding: 20px;
            border-radius: 8px;
            margin-bottom: 30px;
        }

        .job-info h2 {
            color: #2563eb;
            margin-bottom: 15px;
        }

        .job-info p {
            margin: 10px 0;
            line-height: 1.6;
            overflow-wrap: anywhere;
        }

        .assessment {
            margin-top: 20px;
            padding: 25px;
            background: #f9fafb;
            border: 1px solid #e5e7eb;
            border-radius: 8px;
            line-height: 1.8;
            overflow-wrap: anywhere;
        }

        .assessment h2 {
            color: #1d4ed8;
            font-size: 21px;
            margin: 25px 0 12px;
        }

        .assessment h3 {
            color: #2563eb;
            font-size: 18px;
            margin: 22px 0 10px;
        }

        .assessment p {
            margin: 10px 0;
            color: #374151;
        }

        .assessment strong {
            color: #111827;
        }

        .assessment ul {
            margin: 10px 0 18px 25px;
            padding-left: 15px;
        }

        .assessment li {
            margin: 8px 0;
            padding-left: 5px;
            color: #374151;
        }

        .assessment hr {
            border: 0;
            border-top: 1px solid #d1d5db;
            margin: 22px 0;
        }

        .numbered-point {
            padding-left: 8px;
        }

        .back-button {
            display: inline-block;
            margin-top: 25px;
            margin-right: 10px;
            padding: 11px 20px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .back-button:hover {
            background: #1d4ed8;
        }

        @media (max-width: 600px) {

            .result-container {
                width: 94%;
                margin: 20px auto;
            }

            .result-card {
                padding: 18px;
            }

            .assessment {
                padding: 15px;
            }

            .back-button {
                margin-right: 5px;
            }
        }

    </style>

</head>

<body>

<header>

    <h2>AI Job Portal</h2>

    <a href="<%= contextPath %>/candidate-dashboard.html">
        Dashboard
    </a>

</header>

<main class="result-container">

    <div class="result-card">

        <h1>AI Resume Analysis Report</h1>

        <div class="job-info">

            <h2><%= escapeHtml(job.getJobTitle()) %></h2>

            <p>
                <strong>Company:</strong>
                <%= escapeHtml(job.getCompanyName()) %>
            </p>

            <p>
                <strong>Location:</strong>
                <%= escapeHtml(job.getLocation()) %>
            </p>

            <p>
                <strong>Required Skills:</strong>
                <%= escapeHtml(job.getRequiredSkills()) %>
            </p>

        </div>

        <h2>AI Assessment</h2>

        <div class="assessment">
            <%= formattedAssessment %>
        </div>

        <a href="<%= contextPath %>/browse-jobs"
           class="back-button">
            Back to Jobs
        </a>

        <a href="<%= contextPath %>/candidate-dashboard.html"
           class="back-button">
            Candidate Dashboard
        </a>

    </div>

</main>

</body>
</html>
