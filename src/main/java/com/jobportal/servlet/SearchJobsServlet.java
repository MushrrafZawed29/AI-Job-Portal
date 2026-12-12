
package com.jobportal.servlet;

import java.io.IOException;
import java.util.List;

import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/search-jobs")
public class SearchJobsServlet extends HttpServlet {

    private JobDAO jobDAO;

    @Override
    public void init() {
        jobDAO = new JobDAO();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String keyword = request.getParameter("keyword");

        if (keyword == null) {
            keyword = "";
        }

        keyword = keyword.trim();

        List<Job> jobs;

        if (keyword.isEmpty()) {
            jobs = jobDAO.getAllJobs();
        } else {
            jobs = jobDAO.searchJobs(keyword);
        }

        request.setAttribute("jobs", jobs);
        request.setAttribute("keyword", keyword);

        request.getRequestDispatcher("/search-jobs.jsp")
               .forward(request, response);
    }
}
