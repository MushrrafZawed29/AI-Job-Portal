
package com.jobportal.servlet;

import java.io.IOException;

import com.jobportal.dao.ApplicationDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/withdraw-application")
public class WithdrawApplicationServlet extends HttpServlet {

    private ApplicationDAO applicationDAO;

    @Override
    public void init() throws ServletException {
        applicationDAO = new ApplicationDAO();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null
                || !"CANDIDATE".equals(session.getAttribute("userRole"))
                || !(session.getAttribute("userId") instanceof Integer)) {

            response.sendRedirect("login.html");
            return;
        }

        int candidateId = (Integer) session.getAttribute("userId");

        try {

            int applicationId = Integer.parseInt(
                    request.getParameter("applicationId"));

            boolean withdrawn = applicationDAO.withdrawApplication(
                    applicationId, candidateId);

            if (withdrawn) {
                response.sendRedirect("my-applications?withdrawn=success");
            } else {
                response.sendRedirect("my-applications?withdrawn=failed");
            }

        } catch (NumberFormatException e) {

            response.sendRedirect("my-applications?withdrawn=failed");
        }
    }
}
