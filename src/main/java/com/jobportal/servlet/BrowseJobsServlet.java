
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

@WebServlet("/browse-jobs")
public class BrowseJobsServlet extends HttpServlet {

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

        // User is not logged in
        if (session == null
                || session.getAttribute("userId") == null) {

            session = request.getSession(true);

            session.setAttribute(
                "redirectAfterLogin",
                "browse-jobs"
            );

            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        // Only candidates can browse jobs
        if (!"CANDIDATE".equals(session.getAttribute("userRole"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only candidates can browse jobs."
            );
            return;
        }

        try {

            List<Job> jobs = jobDAO.getAllJobs();

            request.setAttribute("jobs", jobs);

            request.getRequestDispatcher("/browse-jobs.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            getServletContext().log("Browse jobs error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to load available jobs."
            );
        }
    }
}
