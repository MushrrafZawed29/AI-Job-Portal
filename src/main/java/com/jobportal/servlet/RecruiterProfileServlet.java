
package com.jobportal.servlet;

import java.io.IOException;

import com.jobportal.dao.UserDAO;
import com.jobportal.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/recruiter-profile")
public class RecruiterProfileServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"RECRUITER".equals(session.getAttribute("userRole"))) {

            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Only recruiters can view this profile.");
            return;
        }

        Object userIdObject = session.getAttribute("userId");

        if (!(userIdObject instanceof Integer)) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        int userId = (Integer) userIdObject;

        try {

            User user = userDAO.getUserById(userId);

            if (user == null || !"RECRUITER".equals(user.getRole())) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Recruiter profile not found.");
                return;
            }

            request.setAttribute("user", user);

            request.getRequestDispatcher("/recruiter-profile.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            log("Unable to load recruiter profile", e);

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load recruiter profile.");
        }
    }
}
