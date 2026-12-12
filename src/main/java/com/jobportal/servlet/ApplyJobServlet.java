package com.jobportal.servlet;

import java.io.IOException;

import com.jobportal.dao.ApplicationDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/apply-job")
public class ApplyJobServlet extends HttpServlet {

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

        if (session == null
                || session.getAttribute("userId") == null
                || !"CANDIDATE".equals(session.getAttribute("userRole"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only candidates can apply for jobs."
            );
            return;
        }

        try {
            int jobId = Integer.parseInt(request.getParameter("jobId"));
            int candidateId = (Integer) session.getAttribute("userId");

            if (jobId <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            boolean applied = applicationDAO.applyForJob(jobId, candidateId);

            if (applied) {
                response.sendRedirect(
                    request.getContextPath() + "/browse-jobs?applied=success"
                );
            } else {
                response.sendRedirect(
                    request.getContextPath() + "/job-details?jobId="
                    + jobId + "&applied=duplicate"
                );
            }

        } catch (NumberFormatException e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid Job ID."
            );
        } catch (Exception e) {
            getServletContext().log("Job application error", e);
            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to submit application."
            );
        }
    }
}