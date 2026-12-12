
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

@WebServlet("/edit-job")
public class EditJobServlet extends HttpServlet {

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
                || !"RECRUITER".equals(session.getAttribute("userRole"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only recruiters can edit jobs."
            );
            return;
        }

        try {

            int recruiterId = (Integer) session.getAttribute("userId");
            int jobId = Integer.parseInt(request.getParameter("jobId"));

            Job job = jobDAO.getJobById(jobId);

            if (job == null || job.getRecruiterId() != recruiterId) {

                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Job not found."
                );
                return;
            }

            request.setAttribute("job", job);

            request.getRequestDispatcher("/edit-job.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid Job ID."
            );

        } catch (Exception e) {

            getServletContext().log("Edit job error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to load job details."
            );
        }
    }
}
