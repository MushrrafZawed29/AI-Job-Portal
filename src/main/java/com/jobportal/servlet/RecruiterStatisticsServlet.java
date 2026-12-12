
package com.jobportal.servlet;

import com.jobportal.dao.ApplicationDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Map;

@WebServlet("/recruiter-statistics")
public class RecruiterStatisticsServlet extends HttpServlet {

    private ApplicationDAO applicationDAO;

    @Override
    public void init() {
        applicationDAO = new ApplicationDAO();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        String contextPath = request.getContextPath();

        // CHECK RECRUITER LOGIN

        if (session == null
                || session.getAttribute("userId") == null
                || !"RECRUITER".equals(session.getAttribute("userRole"))) {

            response.sendRedirect(contextPath + "/login.html");
            return;
        }

        Object userIdObject = session.getAttribute("userId");

        if (!(userIdObject instanceof Integer)) {
            response.sendRedirect(contextPath + "/login.html");
            return;
        }

        int recruiterId = (Integer) userIdObject;

        try {

            Map<String, Integer> statistics =
                    applicationDAO.getApplicationStatistics(recruiterId);

            request.setAttribute("statistics", statistics);

            request.getRequestDispatcher("/recruiter-statistics.jsp")
                    .forward(request, response);

        } catch (RuntimeException e) {

            getServletContext().log(
                    "Recruiter statistics error", e);

            throw new ServletException(
                    "Unable to load recruiter statistics.", e);
        }
    }
}
