
package com.jobportal.servlet;

import java.io.IOException;

import com.jobportal.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/update-candidate-profile")
public class UpdateCandidateProfileServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"CANDIDATE".equals(session.getAttribute("userRole"))) {

            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        Object userIdObject = session.getAttribute("userId");

        if (!(userIdObject instanceof Integer)) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        int userId = (Integer) userIdObject;

        String fullName = request.getParameter("fullName");
        String skills = request.getParameter("skills");

        if (fullName == null || fullName.trim().isEmpty() ||
            skills == null || skills.trim().isEmpty()) {

            response.sendRedirect("edit-profile.jsp?error=empty");
            return;
        }

        fullName = fullName.trim();
        skills = skills.trim();

        if (fullName.length() > 100 || skills.length() > 500) {
            response.sendRedirect("edit-profile.jsp?error=length");
            return;
        }

        try {

            boolean updated = userDAO.updateCandidateProfile(
                userId, fullName, skills
            );

            if (updated) {

                response.sendRedirect("candidate-profile?updated=success");

            } else {

                response.sendRedirect("edit-profile.jsp?error=failed");
            }

        } catch (Exception e) {

            log("Unable to update candidate profile", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to update candidate profile."
            );
        }
    }
}
