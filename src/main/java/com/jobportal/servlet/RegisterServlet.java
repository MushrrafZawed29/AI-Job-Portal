
package com.jobportal.servlet;

import java.io.IOException;

import com.jobportal.dao.UserDAO;
import com.jobportal.model.User;
import com.jobportal.util.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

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

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        response.setContentType("text/html;charset=UTF-8");

        if (fullName == null || fullName.isBlank()
                || email == null || email.isBlank()
                || password == null || password.isBlank()
                || role == null
                || (!role.equals("CANDIDATE")
                    && !role.equals("RECRUITER"))) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Please provide valid registration details."
            );
            return;
        }

        if (password.length() < 8) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Password must contain at least 8 characters."
            );
            return;
        }

        try {
            User user = new User(
                fullName.trim(),
                email.trim().toLowerCase(),
                password,
                role
            );

            String hashedPassword =
                PasswordUtil.hashPassword(password);

            boolean registered =
                userDAO.registerUser(user, hashedPassword);

            if (registered) {
                response.getWriter().println(
                    "<h2>Registration Successful!</h2>"
                );
            } else {
                response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Registration failed. Please try again."
                );
            }

        } catch (Exception e) {
            getServletContext().log("Registration error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to complete registration."
            );
        }
    }
}
