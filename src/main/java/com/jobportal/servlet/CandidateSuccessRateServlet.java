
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

@WebServlet("/candidate-success-rate")
public class CandidateSuccessRateServlet extends HttpServlet {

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

        if (session == null ||
            !"CANDIDATE".equals(session.getAttribute("userRole"))) {

            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        Object userId = session.getAttribute("userId");

        if (!(userId instanceof Integer)) {
            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        int candidateId = (Integer) userId;

        try {
            Map<String, Integer> statistics =
                    applicationDAO.getCandidateApplicationStatistics(candidateId);

            request.setAttribute("statistics", statistics);

            request.getRequestDispatcher(
                "/candidate-success-rate.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            getServletContext().log("Candidate success rate error", e);
            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to load application statistics."
            );
        }
    }
}
