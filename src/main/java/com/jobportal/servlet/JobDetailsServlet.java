
package com.jobportal.servlet;

import java.io.IOException;

import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/job-details")
public class JobDetailsServlet extends HttpServlet {

    private JobDAO jobDAO;

    @Override
    public void init() {
        jobDAO = new JobDAO();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null
                || session.getAttribute("userId") == null
                || !"CANDIDATE".equals(session.getAttribute("userRole"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only candidates can view job details."
            );
            return;
        }

        try {

            String id = request.getParameter("jobId");

            if (id == null || id.trim().isEmpty()) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Job ID is required."
                );
                return;
            }

            int jobId;

            try {
                jobId = Integer.parseInt(id);
            } catch (NumberFormatException e) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid Job ID."
                );
                return;
            }

            if (jobId <= 0) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid Job ID."
                );
                return;
            }

            Job job = jobDAO.getJobById(jobId);

            if (job == null) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Job not found."
                );
                return;
            }

            request.setAttribute("job", job);

            request.getRequestDispatcher("/job-details.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            getServletContext().log("Job details error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to load job details."
            );
        }
    }
}
