
package com.jobportal.servlet;

import java.io.IOException;

import com.jobportal.dao.ApplicationDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/update-application-status")
public class UpdateApplicationStatusServlet extends HttpServlet {

    private ApplicationDAO applicationDAO;

    @Override
    public void init() {
        applicationDAO = new ApplicationDAO();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"RECRUITER".equals(session.getAttribute("userRole"))) {

            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Only recruiters can update application status.");
            return;
        }

        Object userIdObject = session.getAttribute("userId");

        if (!(userIdObject instanceof Integer)) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        int recruiterId = (Integer) userIdObject;

        try {

            int applicationId = Integer.parseInt(
                    request.getParameter("applicationId"));

            String status = request.getParameter("status");

            if (applicationId <= 0 || status == null ||
                !(status.equals("SHORTLISTED") ||
                  status.equals("REJECTED") ||
                  status.equals("INTERVIEW"))) {

                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid application details or status.");
                return;
            }

            boolean updated = applicationDAO.updateApplicationStatus(
                    applicationId, recruiterId, status);

            if (updated) {
                response.sendRedirect("view-applicants?updated=success");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Application not found.");
            }

        } catch (NumberFormatException e) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid application ID.");

        } catch (Exception e) {

            log("Error updating application status", e);

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to update application status.");
        }
    }
}
