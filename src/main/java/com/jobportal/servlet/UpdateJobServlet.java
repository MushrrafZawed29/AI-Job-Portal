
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

@WebServlet("/update-job")
public class UpdateJobServlet extends HttpServlet {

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
                || session.getAttribute("userId") == null
                || !"RECRUITER".equals(session.getAttribute("userRole"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only recruiters can update jobs."
            );
            return;
        }

        try {

            int recruiterId = (Integer) session.getAttribute("userId");

            int jobId = Integer.parseInt(
                request.getParameter("jobId")
            );

            String jobTitle = request.getParameter("jobTitle");
            String companyName = request.getParameter("companyName");
            String location = request.getParameter("location");
            double salary = Double.parseDouble(
                request.getParameter("salary")
            );
            String jobDescription = request.getParameter("jobDescription");
            String requiredSkills = request.getParameter("requiredSkills");

            if (jobTitle == null || jobTitle.trim().isEmpty()
                    || companyName == null || companyName.trim().isEmpty()
                    || location == null || location.trim().isEmpty()
                    || jobDescription == null || jobDescription.trim().isEmpty()
                    || requiredSkills == null || requiredSkills.trim().isEmpty()
                    || salary < 0) {

                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Please provide valid job details."
                );
                return;
            }

            Job job = new Job();

            job.setJobId(jobId);
            job.setJobTitle(jobTitle.trim());
            job.setCompanyName(companyName.trim());
            job.setLocation(location.trim());
            job.setSalary(salary);
            job.setJobDescription(jobDescription.trim());
            job.setRequiredSkills(requiredSkills.trim());

            boolean updated = jobDAO.updateJob(job, recruiterId);

            if (updated) {
                response.sendRedirect("manage-jobs?updated=success");
            } else {
                response.sendRedirect("manage-jobs?updated=failed");
            }

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid job ID or salary."
            );

        } catch (Exception e) {

            getServletContext().log("Update job error", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to update job."
            );
        }
    }
}
