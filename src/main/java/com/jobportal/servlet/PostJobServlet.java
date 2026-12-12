
package com.jobportal.servlet;

import java.io.IOException;

import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/post-job")
public class PostJobServlet extends HttpServlet {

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

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null
                || session.getAttribute("userId") == null
                || !"RECRUITER".equals(session.getAttribute("userRole"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only recruiters can post jobs."
            );
            return;
        }

        try {

            int recruiterId = (Integer) session.getAttribute("userId");

            String jobTitle = request.getParameter("jobTitle");
            String companyName = request.getParameter("companyName");
            String location = request.getParameter("location");
            String salaryInput = request.getParameter("salary");
            String jobDescription = request.getParameter("jobDescription");
            String requiredSkills = request.getParameter("requiredSkills");

            if (jobTitle == null || jobTitle.isBlank()
                    || companyName == null || companyName.isBlank()
                    || jobDescription == null || jobDescription.isBlank()) {

                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Required fields are missing."
                );
                return;
            }

            double salary = 0;

            if (salaryInput != null && !salaryInput.isBlank()) {
                salary = Double.parseDouble(salaryInput);
            }

            if (salary < 0) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Salary cannot be negative."
                );
                return;
            }

            Job job = new Job();

            job.setRecruiterId(recruiterId);
            job.setJobTitle(jobTitle.trim());
            job.setCompanyName(companyName.trim());
            job.setLocation(location);
            job.setSalary(salary);
            job.setJobDescription(jobDescription);
            job.setRequiredSkills(requiredSkills);

            boolean posted = jobDAO.postJob(job);

            if (posted) {
                response.sendRedirect("recruiter-dashboard.html?posted=success");
            } else {
                response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to post job."
                );
            }

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Please enter a valid salary."
            );

        } catch (Exception e) {

            getServletContext().log("Job posting error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to complete job posting."
            );
        }
    }
}
