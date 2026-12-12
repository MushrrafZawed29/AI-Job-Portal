
package com.jobportal.servlet;

import com.jobportal.dao.JobDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/job-performance")
public class JobPerformanceServlet extends HttpServlet {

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

        String contextPath = request.getContextPath();

        if (session == null
                || session.getAttribute("userId") == null
                || !"RECRUITER".equals(session.getAttribute("userRole"))) {

            response.sendRedirect(contextPath + "/login.html");
            return;
        }

        Object userId = session.getAttribute("userId");

        if (!(userId instanceof Integer)) {
            response.sendRedirect(contextPath + "/login.html");
            return;
        }

        int recruiterId = (Integer) userId;

        try {
            List<Map<String, Object>> jobStatistics =
                    jobDAO.getJobPerformanceStatistics(recruiterId);

            request.setAttribute("jobStatistics", jobStatistics);

            request.getRequestDispatcher("/job-performance.jsp")
                    .forward(request, response);

        } catch (RuntimeException e) {

            getServletContext().log("Job performance statistics error", e);

            throw new ServletException(
                    "Unable to load job performance statistics.", e);
        }
    }
}
