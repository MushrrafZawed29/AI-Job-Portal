
package com.jobportal.servlet;

import java.io.IOException;
import java.util.List;

import com.jobportal.dao.ApplicationDAO;
import com.jobportal.model.Application;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/view-applicants")
public class ViewApplicantsServlet extends HttpServlet {

    private ApplicationDAO applicationDAO;

    @Override
    public void init() {
        applicationDAO = new ApplicationDAO();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null
                || session.getAttribute("userId") == null
                || !"RECRUITER".equals(session.getAttribute("userRole"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only recruiters can view applicants."
            );
            return;
        }

        try {
            int recruiterId = (Integer) session.getAttribute("userId");

            List<Application> applicants =
                    applicationDAO.getApplicantsByRecruiterId(recruiterId);

            request.setAttribute("applicants", applicants);

            request.getRequestDispatcher("/view-applicants.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            getServletContext().log("View applicants error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to load applicants."
            );
        }
    }
}
