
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

@WebServlet("/job-recommendations")
public class JobRecommendationsServlet extends HttpServlet {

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
                || !"CANDIDATE".equals(session.getAttribute("userRole"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only candidates can access job recommendations."
            );
            return;
        }

        try {

            String candidateSkills =
                (String) session.getAttribute("candidateSkills");

            List<Job> recommendedJobs =
                jobDAO.getRecommendedJobs(candidateSkills);

            request.setAttribute(
                "recommendedJobs",
                recommendedJobs
            );

            request.getRequestDispatcher(
                "/job-recommendations.jsp"
            ).forward(request, response);

        } catch (Exception e) {

            getServletContext().log(
                "Job recommendation error", e
            );

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to load job recommendations."
            );
        }
    }
}
