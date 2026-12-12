
package com.jobportal.dao;

import com.jobportal.util.DBConnection;
import com.jobportal.model.Application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class ApplicationDAO {

    // APPLY FOR JOB
    public boolean applyForJob(int jobId, int candidateId) {

        String sql = "INSERT INTO applications "
                   + "(job_id, candidate_id, application_status) "
                   + "VALUES (?, ?, 'APPLIED')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ps.setInt(2, candidateId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                return false;
            }

            throw new RuntimeException("Unable to apply for job.", e);
        }
    }

    // WITHDRAW JOB APPLICATION
    public boolean withdrawApplication(int applicationId, int candidateId) {

        String sql = "UPDATE applications "
                   + "SET application_status = 'WITHDRAWN' "
                   + "WHERE application_id = ? "
                   + "AND candidate_id = ? "
                   + "AND application_status = 'APPLIED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, applicationId);
            ps.setInt(2, candidateId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to withdraw application.", e);
        }
    }

    // GET APPLICATIONS BY CANDIDATE ID
    public List<Application> getApplicationsByCandidateId(int candidateId) {

        List<Application> applications = new ArrayList<>();

        String sql = "SELECT * FROM applications "
                   + "WHERE candidate_id = ? "
                   + "ORDER BY applied_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, candidateId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Application application = new Application();

                    application.setApplicationId(rs.getInt("application_id"));
                    application.setJobId(rs.getInt("job_id"));
                    application.setCandidateId(rs.getInt("candidate_id"));
                    application.setApplicationStatus(rs.getString("application_status"));
                    application.setAppliedAt(rs.getTimestamp("applied_at"));

                    applications.add(application);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch applications.", e);
        }

        return applications;
    }

    // GET APPLICANTS FOR RECRUITER'S JOBS
    public List<Application> getApplicantsByRecruiterId(int recruiterId) {

        List<Application> applications = new ArrayList<>();

        String sql = "SELECT a.* FROM applications a "
                   + "INNER JOIN jobs j ON a.job_id = j.job_id "
                   + "WHERE j.recruiter_id = ? "
                   + "ORDER BY a.applied_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, recruiterId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Application application = new Application();

                    application.setApplicationId(rs.getInt("application_id"));
                    application.setJobId(rs.getInt("job_id"));
                    application.setCandidateId(rs.getInt("candidate_id"));
                    application.setApplicationStatus(rs.getString("application_status"));
                    application.setAppliedAt(rs.getTimestamp("applied_at"));

                    applications.add(application);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch recruiter applicants.", e);
        }

        return applications;
    }

    // GET ONE CANDIDATE'S APPLICATION HISTORY FOR RECRUITER
    public List<Application> getCandidateApplicationHistory(
            int candidateId, int recruiterId) {

        List<Application> applications = new ArrayList<>();

        String sql = "SELECT a.*, j.job_title, j.company_name "
                   + "FROM applications a "
                   + "INNER JOIN jobs j ON a.job_id = j.job_id "
                   + "WHERE a.candidate_id = ? "
                   + "AND j.recruiter_id = ? "
                   + "ORDER BY a.applied_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, candidateId);
            ps.setInt(2, recruiterId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Application application = new Application();

                    application.setApplicationId(rs.getInt("application_id"));
                    application.setJobId(rs.getInt("job_id"));
                    application.setCandidateId(rs.getInt("candidate_id"));
                    application.setApplicationStatus(
                            rs.getString("application_status"));
                    application.setAppliedAt(rs.getTimestamp("applied_at"));

                    application.setJobTitle(rs.getString("job_title"));
                    application.setCompanyName(rs.getString("company_name"));

                    applications.add(application);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to fetch candidate application history.", e);
        }

        return applications;
    }

    // UPDATE APPLICATION STATUS
    public boolean updateApplicationStatus(
            int applicationId,
            int recruiterId,
            String status) {

        String sql = "UPDATE applications a "
                   + "INNER JOIN jobs j ON a.job_id = j.job_id "
                   + "SET a.application_status = ? "
                   + "WHERE a.application_id = ? "
                   + "AND j.recruiter_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, applicationId);
            ps.setInt(3, recruiterId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to update application status.", e);
        }
    }

    // GET APPLICATION STATISTICS FOR RECRUITER
    public Map<String, Integer> getApplicationStatistics(int recruiterId) {

        Map<String, Integer> statistics = new HashMap<>();

        String sql = "SELECT a.application_status, COUNT(*) AS total "
                   + "FROM applications a "
                   + "INNER JOIN jobs j ON a.job_id = j.job_id "
                   + "WHERE j.recruiter_id = ? "
                   + "GROUP BY a.application_status";

        statistics.put("TOTAL", 0);
        statistics.put("APPLIED", 0);
        statistics.put("SHORTLISTED", 0);
        statistics.put("REJECTED", 0);
        statistics.put("INTERVIEW", 0);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, recruiterId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String status = rs.getString("application_status");
                    int count = rs.getInt("total");

                    statistics.put(status, count);

                    statistics.put(
                        "TOTAL",
                        statistics.get("TOTAL") + count
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to fetch application statistics.", e);
        }

        return statistics;
    }

    // GET APPLICATION SUCCESS STATISTICS FOR CANDIDATE
    public Map<String, Integer> getCandidateApplicationStatistics(
            int candidateId) {

        Map<String, Integer> statistics = new HashMap<>();

        String sql = "SELECT application_status, COUNT(*) AS total "
                   + "FROM applications "
                   + "WHERE candidate_id = ? "
                   + "GROUP BY application_status";

        statistics.put("TOTAL", 0);
        statistics.put("APPLIED", 0);
        statistics.put("SHORTLISTED", 0);
        statistics.put("REJECTED", 0);
        statistics.put("INTERVIEW", 0);
        statistics.put("SUCCESS_RATE", 0);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, candidateId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String status = rs.getString("application_status");
                    int count = rs.getInt("total");

                    statistics.put(status, count);

                    statistics.put(
                        "TOTAL",
                        statistics.get("TOTAL") + count
                    );
                }
            }

            int total = statistics.get("TOTAL");

            int successful = statistics.get("SHORTLISTED")
                            + statistics.get("INTERVIEW");

            if (total > 0) {
                int successRate = (successful * 100) / total;
                statistics.put("SUCCESS_RATE", successRate);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to fetch candidate application statistics.", e
            );
        }

        return statistics;
    }
}
