
package com.jobportal.servlet;

import com.jobportal.dao.ApplicationDAO;
import com.jobportal.model.Application;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/candidate-application-history")
public class CandidateApplicationHistoryServlet extends HttpServlet {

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
            !"RECRUITER".equals(session.getAttribute("role"))) {

            response.sendRedirect("login.jsp");
            return;
        }

        Object recruiterIdObject = session.getAttribute("userId");

        if (!(recruiterIdObject instanceof Integer)) {
            response.sendRedirect("login.jsp");
            return;
        }

        String candidateIdParam = request.getParameter("candidateId");

        try {

            int candidateId = Integer.parseInt(candidateIdParam);
            int recruiterId = (Integer) recruiterIdObject;

            if (candidateId <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            List<Application> applications =
                    applicationDAO.getCandidateApplicationHistory(
                            candidateId, recruiterId);

            request.setAttribute("applications", applications);
            request.setAttribute("candidateId", candidateId);

            request.getRequestDispatcher(
                    "/candidate-application-history.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid candidate ID.");

        } catch (RuntimeException e) {

            throw new ServletException(
                    "Unable to load candidate application history.", e);
        }
    }
}
