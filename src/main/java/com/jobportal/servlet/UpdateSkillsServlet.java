
package com.jobportal.servlet;

import java.io.IOException;

import com.jobportal.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/update-skills")
public class UpdateSkillsServlet extends HttpServlet {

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

            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Only candidates can update skills.");
            return;
        }

        Object userIdObject = session.getAttribute("userId");

        if (!(userIdObject instanceof Integer)) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        int userId = (Integer) userIdObject;

        String skills = request.getParameter("skills");

        if (skills == null || skills.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Skills cannot be empty.");
            return;
        }

        skills = skills.trim();

        if (skills.length() > 500) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Skills cannot exceed 500 characters.");
            return;
        }

        try {

            boolean updated = userDAO.updateCandidateSkills(userId, skills);

            if (updated) {
                session.setAttribute("candidateSkills", skills);
                response.sendRedirect("job-recommendations");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Candidate profile not found.");
            }

        } catch (Exception e) {

            log("Error updating candidate skills", e);

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to update skills.");
        }
    }
}
