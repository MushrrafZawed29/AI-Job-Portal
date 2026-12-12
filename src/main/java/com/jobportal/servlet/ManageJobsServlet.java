
package com.jobportal.servlet;

import java.io.IOException;
import java.util.List;

import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/manage-jobs")
public class ManageJobsServlet extends HttpServlet {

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
                "Only recruiters can manage jobs."
            );
            return;
        }

        try {

            int recruiterId = (Integer) session.getAttribute("userId");

            List<Job> jobs = jobDAO.getJobsByRecruiterId(recruiterId);

            request.setAttribute("jobs", jobs);

            request.getRequestDispatcher("/manage-jobs.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            getServletContext().log("Manage jobs error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to load jobs."
            );
        }
    }
}
