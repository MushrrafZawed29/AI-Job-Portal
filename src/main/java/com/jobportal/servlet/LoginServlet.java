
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

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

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

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Email and password are required."
            );
            return;
        }

        try {

            User user = userDAO.loginUser(
                email.trim().toLowerCase(),
                password
            );

            if (user != null) {

                HttpSession session = request.getSession();

                session.setAttribute("userId", user.getUserId());
                session.setAttribute("userEmail", user.getEmail());
                session.setAttribute("userRole", user.getRole());

                String redirectAfterLogin =
                    (String) session.getAttribute("redirectAfterLogin");

                session.removeAttribute("redirectAfterLogin");

                if ("CANDIDATE".equals(user.getRole())) {

                    session.setAttribute(
                        "candidateSkills",
                        user.getSkills()
                    );

                    if ("browse-jobs".equals(redirectAfterLogin)) {

                        response.sendRedirect(
                            request.getContextPath() + "/browse-jobs"
                        );

                    } else {

                        response.sendRedirect(
                            request.getContextPath() + "/candidate-dashboard.html"
                        );
                    }

                } else if ("RECRUITER".equals(user.getRole())) {

                    response.sendRedirect(
                        request.getContextPath() + "/recruiter-dashboard.html"
                    );

                } else {

                    response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "Invalid user role."
                    );
                }

            } else {

                response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Invalid email or password."
                );
            }

        } catch (Exception e) {

            getServletContext().log("Login error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to complete login."
            );
        }
    }
}
