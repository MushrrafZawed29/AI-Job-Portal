
package com.jobportal.servlet;

import com.jobportal.dao.UserDAO;
import com.jobportal.util.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/change-password")
public class ChangePasswordServlet extends HttpServlet {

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

        HttpSession session = request.getSession(false);

        // CHECK LOGIN SESSION

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Object userIdObject = session.getAttribute("userId");

        if (!(userIdObject instanceof Integer)) {
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = (Integer) userIdObject;

        // GET FORM DATA

        String currentPassword =
            request.getParameter("currentPassword");

        String newPassword =
            request.getParameter("newPassword");

        String confirmPassword =
            request.getParameter("confirmPassword");

        // VALIDATION

        if (currentPassword == null || newPassword == null
                || confirmPassword == null
                || currentPassword.isBlank()
                || newPassword.isBlank()
                || confirmPassword.isBlank()) {

            response.sendRedirect(
                "change-password.jsp?error=empty"
            );
            return;
        }

        if (newPassword.length() < 8) {

            response.sendRedirect(
                "change-password.jsp?error=weak"
            );
            return;
        }

        if (!newPassword.equals(confirmPassword)) {

            response.sendRedirect(
                "change-password.jsp?error=mismatch"
            );
            return;
        }

        if (currentPassword.equals(newPassword)) {

            response.sendRedirect(
                "change-password.jsp?error=same"
            );
            return;
        }

        // HASH NEW PASSWORD

        String hashedPassword =
            PasswordUtil.hashPassword(newPassword);

        // CHANGE PASSWORD

        boolean updated = userDAO.changePassword(
            userId,
            currentPassword,
            hashedPassword
        );

        if (updated) {

            response.sendRedirect(
                "change-password.jsp?success=true"
            );

        } else {

            response.sendRedirect(
                "change-password.jsp?error=incorrect"
            );
        }
    }
}
