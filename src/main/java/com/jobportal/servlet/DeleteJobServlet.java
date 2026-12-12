
package com.jobportal.servlet;

import com.jobportal.dao.JobDAO;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/delete-job")
public class DeleteJobServlet extends HttpServlet {

    private JobDAO jobDAO;

    @Override
    public void init() {
        jobDAO = new JobDAO();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null
                || !"RECRUITER".equals(session.getAttribute("userRole"))
                || !(session.getAttribute("userId") instanceof Integer)) {

            response.sendRedirect("login.html");
            return;
        }

        int recruiterId = (Integer) session.getAttribute("userId");

        try {
            int jobId = Integer.parseInt(
                request.getParameter("jobId")
            );

            boolean deleted = jobDAO.deleteJob(jobId, recruiterId);

            if (deleted) {
                response.sendRedirect("manage-jobs?deleted=success");
            } else {
                response.sendRedirect("manage-jobs?deleted=failed");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("manage-jobs?deleted=failed");
        }
    }
}
