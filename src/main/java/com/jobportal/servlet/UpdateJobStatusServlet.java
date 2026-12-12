
package com.jobportal.servlet;

import com.jobportal.dao.JobDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/update-job-status")
public class UpdateJobStatusServlet extends HttpServlet {

    private JobDAO jobDAO;

    @Override
    public void init() {
        jobDAO = new JobDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"RECRUITER".equals(session.getAttribute("role")) ||
            !(session.getAttribute("userId") instanceof Integer)) {

            response.sendRedirect("login.html");
            return;
        }

        int recruiterId = (Integer) session.getAttribute("userId");

        try {
            int jobId = Integer.parseInt(request.getParameter("jobId"));
            String jobStatus = request.getParameter("jobStatus");

            if (!"ACTIVE".equals(jobStatus) &&
                !"CLOSED".equals(jobStatus)) {

                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            boolean updated = jobDAO.updateJobStatus(
                jobId, recruiterId, jobStatus
            );

            if (updated) {
                response.sendRedirect("manage-jobs?updated=success");
            } else {
                response.sendRedirect("manage-jobs?updated=failed");
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
