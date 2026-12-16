
package com.jobportal.servlet;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.jobportal.dao.JobDAO;
import com.jobportal.dao.UserDAO;
import com.jobportal.model.Job;
import com.jobportal.util.GeminiAIService;
import com.jobportal.util.ResumeTextExtractor;

@WebServlet("/analyze-resume")
public class AnalyzeResumeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Path UPLOAD_DIRECTORY =
            Paths.get("C:/AIJobPortalUploads")
                    .toAbsolutePath()
                    .normalize();

    private final JobDAO jobDAO = new JobDAO();
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Verify candidate session
        if (session == null
                || !"CANDIDATE".equals(session.getAttribute("userRole"))
                || !(session.getAttribute("userId") instanceof Integer)) {

            response.sendRedirect(
                    request.getContextPath() + "/login.html"
            );
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        try {

            int jobId = Integer.parseInt(
                    request.getParameter("jobId")
            );

            Job job = jobDAO.getJobById(jobId);

            if (job == null) {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Job not found."
                );
                return;
            }

            if (!"ACTIVE".equalsIgnoreCase(job.getJobStatus())) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "This job is currently not active."
                );
                return;
            }

            String resumeFile =
                    userDAO.getCandidateResumeFile(userId);

            if (resumeFile == null || resumeFile.isBlank()) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Please upload your resume first."
                );
                return;
            }

            Path resumePath =
                    UPLOAD_DIRECTORY.resolve(resumeFile)
                            .normalize();

            if (!resumePath.startsWith(UPLOAD_DIRECTORY)
                    || !Files.isRegularFile(resumePath)) {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Resume file not found."
                );
                return;
            }

            String resumeText;

            try (InputStream inputStream =
                    Files.newInputStream(resumePath)) {

                resumeText =
                        ResumeTextExtractor.extractText(inputStream);
            }

            if (resumeText == null || resumeText.isBlank()) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Unable to extract readable text from resume."
                );
                return;
            }

            StringBuilder prompt = new StringBuilder();

            prompt.append("""
                    You are an experienced technical recruiter
                    and professional resume evaluator.

                    Analyze the candidate's resume against the
                    selected job description.

                    Evaluate only information supported by the resume.
                    Do not invent skills, qualifications, experience,
                    projects, or achievements.

                    Distinguish between skills demonstrated through
                    projects or experience and skills merely mentioned.

                    JOB DETAILS:

                    """);

            prompt.append("Job Title: ")
                    .append(job.getJobTitle())
                    .append("\n");

            prompt.append("Company: ")
                    .append(job.getCompanyName())
                    .append("\n");

            prompt.append("Location: ")
                    .append(job.getLocation())
                    .append("\n");

            prompt.append("Required Skills: ")
                    .append(job.getRequiredSkills())
                    .append("\n");

            prompt.append("Job Description:\n")
                    .append(job.getJobDescription())
                    .append("\n\n");

            prompt.append("""
                    CANDIDATE RESUME:

                    """);

            prompt.append(resumeText);

            prompt.append("""

                    ASSESSMENT REQUIREMENTS:

                    1. Overall suitability for this job.
                    2. Relevant skills demonstrated in the resume.
                    3. Missing or insufficiently demonstrated skills.
                    4. Relevant projects and work experience.
                    5. Candidate strengths for this particular role.
                    6. Specific recommendations to improve the resume
                       and job readiness.

                    Use clear headings and bullet points.
                    Be objective, honest, and specific.

                    Do not assume a skill is mastered merely because
                    its name appears in the resume.

                    If evidence is insufficient, clearly mention it.
                    """);

            String aiAssessment =
                    GeminiAIService.generateResponse(
                            prompt.toString()
                    );

            request.setAttribute("job", job);
            request.setAttribute("aiAssessment", aiAssessment);

            request.getRequestDispatcher(
                    "/ai-resume-result.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid job ID."
            );

        } catch (Exception e) {

            getServletContext().log(
                    "Resume analysis failed", e
            );

            throw new ServletException(
                    "Resume analysis failed: " + e.getMessage(),
                    e
            );
        }
    }
}
