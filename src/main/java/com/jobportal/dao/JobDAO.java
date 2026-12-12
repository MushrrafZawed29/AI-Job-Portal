
package com.jobportal.dao;

import com.jobportal.model.Job;
import com.jobportal.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class JobDAO {

    // POST NEW JOB
    public boolean postJob(Job job) {

        String sql = "INSERT INTO jobs "
                   + "(recruiter_id, job_title, company_name, "
                   + "location, salary, job_description, required_skills) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, job.getRecruiterId());
            ps.setString(2, job.getJobTitle());
            ps.setString(3, job.getCompanyName());
            ps.setString(4, job.getLocation());
            ps.setDouble(5, job.getSalary());
            ps.setString(6, job.getJobDescription());
            ps.setString(7, job.getRequiredSkills());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(
                "Job posting failed: " + e.getMessage(), e
            );
        }
    }

    // GET JOBS POSTED BY A RECRUITER
    public List<Job> getJobsByRecruiterId(int recruiterId) {

        List<Job> jobs = new ArrayList<>();

        String sql = "SELECT * FROM jobs "
                   + "WHERE recruiter_id = ? "
                   + "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, recruiterId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Job job = new Job();

                    job.setJobId(rs.getInt("job_id"));
                    job.setRecruiterId(rs.getInt("recruiter_id"));
                    job.setJobTitle(rs.getString("job_title"));
                    job.setCompanyName(rs.getString("company_name"));
                    job.setLocation(rs.getString("location"));
                    job.setSalary(rs.getDouble("salary"));
                    job.setJobDescription(rs.getString("job_description"));
                    job.setRequiredSkills(rs.getString("required_skills"));
                    job.setJobStatus(rs.getString("job_status"));

                    jobs.add(job);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to fetch recruiter jobs: " + e.getMessage(), e
            );
        }

        return jobs;
    }

    // GET ALL AVAILABLE JOBS
    public List<Job> getAllJobs() {

        List<Job> jobs = new ArrayList<>();

        String sql = "SELECT * FROM jobs "
                   + "WHERE job_status = 'ACTIVE' "
                   + "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Job job = new Job();

                job.setJobId(rs.getInt("job_id"));
                job.setRecruiterId(rs.getInt("recruiter_id"));
                job.setJobTitle(rs.getString("job_title"));
                job.setCompanyName(rs.getString("company_name"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setJobDescription(rs.getString("job_description"));
                job.setRequiredSkills(rs.getString("required_skills"));
                job.setJobStatus(rs.getString("job_status"));

                jobs.add(job);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to fetch all jobs: " + e.getMessage(), e
            );
        }

        return jobs;
    }

    // GET JOB DETAILS BY JOB ID
    public Job getJobById(int jobId) {

        Job job = null;

        String sql = "SELECT * FROM jobs WHERE job_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    job = new Job();

                    job.setJobId(rs.getInt("job_id"));
                    job.setRecruiterId(rs.getInt("recruiter_id"));
                    job.setJobTitle(rs.getString("job_title"));
                    job.setCompanyName(rs.getString("company_name"));
                    job.setLocation(rs.getString("location"));
                    job.setSalary(rs.getDouble("salary"));
                    job.setJobDescription(rs.getString("job_description"));
                    job.setRequiredSkills(rs.getString("required_skills"));
                    job.setJobStatus(rs.getString("job_status"));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to fetch job details: " + e.getMessage(), e
            );
        }

        return job;
    }

    // GET JOB RECOMMENDATIONS BASED ON CANDIDATE SKILLS
    public List<Job> getRecommendedJobs(String candidateSkills) {

        List<Job> jobs = new ArrayList<>();

        String sql = "SELECT * FROM jobs "
                   + "WHERE job_status = 'ACTIVE' "
                   + "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String requiredSkills = rs.getString("required_skills");

                if (candidateSkills == null || requiredSkills == null) {
                    continue;
                }

                String[] candidateSkillArray = candidateSkills.split(",");
                String[] requiredSkillArray = requiredSkills.split(",");

                int matchedSkills = 0;

                for (String candidateSkill : candidateSkillArray) {

                    for (String requiredSkill : requiredSkillArray) {

                        if (candidateSkill.trim().equalsIgnoreCase(
                                requiredSkill.trim())) {

                            matchedSkills++;
                            break;
                        }
                    }
                }

                if (matchedSkills > 0) {

                    Job job = new Job();

                    job.setJobId(rs.getInt("job_id"));
                    job.setRecruiterId(rs.getInt("recruiter_id"));
                    job.setJobTitle(rs.getString("job_title"));
                    job.setCompanyName(rs.getString("company_name"));
                    job.setLocation(rs.getString("location"));
                    job.setSalary(rs.getDouble("salary"));
                    job.setJobDescription(rs.getString("job_description"));
                    job.setRequiredSkills(requiredSkills);
                    job.setJobStatus(rs.getString("job_status"));

                    jobs.add(job);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to fetch recommended jobs: " + e.getMessage(), e
            );
        }

        return jobs;
    }

    // SEARCH JOBS BY TITLE, COMPANY, LOCATION OR SKILLS
    public List<Job> searchJobs(String keyword) {

        List<Job> jobs = new ArrayList<>();

        String sql = "SELECT * FROM jobs "
                   + "WHERE job_status = 'ACTIVE' "
                   + "AND (job_title LIKE ? "
                   + "OR company_name LIKE ? "
                   + "OR location LIKE ? "
                   + "OR required_skills LIKE ?) "
                   + "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String searchKeyword = "%" + keyword.trim() + "%";

            ps.setString(1, searchKeyword);
            ps.setString(2, searchKeyword);
            ps.setString(3, searchKeyword);
            ps.setString(4, searchKeyword);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Job job = new Job();

                    job.setJobId(rs.getInt("job_id"));
                    job.setRecruiterId(rs.getInt("recruiter_id"));
                    job.setJobTitle(rs.getString("job_title"));
                    job.setCompanyName(rs.getString("company_name"));
                    job.setLocation(rs.getString("location"));
                    job.setSalary(rs.getDouble("salary"));
                    job.setJobDescription(rs.getString("job_description"));
                    job.setRequiredSkills(rs.getString("required_skills"));
                    job.setJobStatus(rs.getString("job_status"));

                    jobs.add(job);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to search jobs: " + e.getMessage(), e
            );
        }

        return jobs;
    }

    // GET JOB PERFORMANCE STATISTICS FOR RECRUITER
    public List<Map<String, Object>> getJobPerformanceStatistics(
            int recruiterId) {

        List<Map<String, Object>> jobStatistics = new ArrayList<>();

        String sql = "SELECT j.job_id, j.job_title, j.company_name, "
                   + "COUNT(a.application_id) AS total_applications, "
                   + "SUM(CASE WHEN a.application_status = 'SHORTLISTED' "
                   + "THEN 1 ELSE 0 END) AS shortlisted, "
                   + "SUM(CASE WHEN a.application_status = 'REJECTED' "
                   + "THEN 1 ELSE 0 END) AS rejected, "
                   + "SUM(CASE WHEN a.application_status = 'INTERVIEW' "
                   + "THEN 1 ELSE 0 END) AS interview "
                   + "FROM jobs j "
                   + "LEFT JOIN applications a ON j.job_id = a.job_id "
                   + "WHERE j.recruiter_id = ? "
                   + "GROUP BY j.job_id, j.job_title, j.company_name "
                   + "ORDER BY total_applications DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, recruiterId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Map<String, Object> stats = new HashMap<>();

                    stats.put("jobId", rs.getInt("job_id"));
                    stats.put("jobTitle", rs.getString("job_title"));
                    stats.put("companyName", rs.getString("company_name"));

                    stats.put(
                        "totalApplications",
                        rs.getInt("total_applications")
                    );

                    stats.put("shortlisted", rs.getInt("shortlisted"));
                    stats.put("rejected", rs.getInt("rejected"));
                    stats.put("interview", rs.getInt("interview"));

                    jobStatistics.add(stats);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to fetch job performance statistics: "
                + e.getMessage(), e
            );
        }

        return jobStatistics;
    }

    // UPDATE JOB STATUS
    public boolean updateJobStatus(
            int jobId, int recruiterId, String jobStatus) {

        String sql = "UPDATE jobs "
                   + "SET job_status = ? "
                   + "WHERE job_id = ? AND recruiter_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, jobStatus);
            ps.setInt(2, jobId);
            ps.setInt(3, recruiterId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to update job status: " + e.getMessage(), e
            );
        }
    }

    // UPDATE JOB DETAILS
    public boolean updateJob(Job job, int recruiterId) {

        String sql = "UPDATE jobs SET "
                   + "job_title = ?, "
                   + "company_name = ?, "
                   + "location = ?, "
                   + "salary = ?, "
                   + "job_description = ?, "
                   + "required_skills = ? "
                   + "WHERE job_id = ? AND recruiter_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, job.getJobTitle());
            ps.setString(2, job.getCompanyName());
            ps.setString(3, job.getLocation());
            ps.setDouble(4, job.getSalary());
            ps.setString(5, job.getJobDescription());
            ps.setString(6, job.getRequiredSkills());
            ps.setInt(7, job.getJobId());
            ps.setInt(8, recruiterId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to update job: " + e.getMessage(), e
            );
        }
    }

    // DELETE JOB
    public boolean deleteJob(int jobId, int recruiterId) {

        String sql = "DELETE FROM jobs "
                   + "WHERE job_id = ? AND recruiter_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ps.setInt(2, recruiterId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to delete job: " + e.getMessage(), e
            );
        }
    }
}
