
package com.jobportal.servlet;

import com.jobportal.dao.CandidateDAO;
import com.jobportal.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/manage-candidates")
public class ManageCandidatesServlet extends HttpServlet {

    private CandidateDAO candidateDAO;

    @Override
    public void init() {
        candidateDAO = new CandidateDAO();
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

        try {

            // GET SEARCH KEYWORD

            String keyword = request.getParameter("keyword");

            List<User> candidates;

            // SEARCH OR FETCH ALL CANDIDATES

            if (keyword == null || keyword.trim().isEmpty()) {

                candidates = candidateDAO.getAllCandidates();
                keyword = "";

            } else {

                keyword = keyword.trim();

                candidates = candidateDAO.searchCandidates(keyword);
            }

            // SET REQUEST ATTRIBUTES

            request.setAttribute("candidates", candidates);
            request.setAttribute("keyword", keyword);

            // FORWARD TO JSP

            request.getRequestDispatcher(
                "/manage-candidates.jsp"
            ).forward(request, response);

        } catch (Exception e) {

            getServletContext().log("Manage Candidates error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to load candidates."
            );
        }
    }
}
