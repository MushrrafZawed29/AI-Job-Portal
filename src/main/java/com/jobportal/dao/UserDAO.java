
package com.jobportal.dao;

import com.jobportal.model.User;
import com.jobportal.util.DBConnection;
import com.jobportal.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // REGISTRATION METHOD

    public boolean registerUser(User user, String hashedPassword) {

        String sql = "INSERT INTO users "
                   + "(full_name, email, password, role, skills) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, hashedPassword);
            ps.setString(4, user.getRole());
            ps.setString(5, user.getSkills());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(
                "Database registration failed: " + e.getMessage(), e
            );
        }
    }

    // LOGIN METHOD

    public User loginUser(String email, String password) {

        String sql = "SELECT user_id, password, role, skills "
                   + "FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String storedPassword = rs.getString("password");

                    boolean valid = PasswordUtil.verifyPassword(
                        password, storedPassword
                    );

                    if (valid) {

                        User user = new User();

                        user.setUserId(rs.getInt("user_id"));
                        user.setEmail(email);
                        user.setRole(rs.getString("role"));
                        user.setSkills(rs.getString("skills"));

                        return user;
                    }
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Database login failed: " + e.getMessage(), e
            );
        }

        return null;
    }

    // UPDATE CANDIDATE SKILLS

    public boolean updateCandidateSkills(int userId, String skills) {

        String sql = "UPDATE users SET skills = ? "
                   + "WHERE user_id = ? AND role = 'CANDIDATE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, skills);
            ps.setInt(2, userId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to update candidate skills: " + e.getMessage(), e
            );
        }
    }

    // GET USER PROFILE BY USER ID

    public User getUserById(int userId) {

        String sql = "SELECT user_id, full_name, email, role, skills "
                   + "FROM users WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    User user = new User();

                    user.setUserId(rs.getInt("user_id"));
                    user.setFullName(rs.getString("full_name"));
                    user.setEmail(rs.getString("email"));
                    user.setRole(rs.getString("role"));
                    user.setSkills(rs.getString("skills"));

                    return user;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to fetch user profile: " + e.getMessage(), e
            );
        }

        return null;
    }

    // UPDATE CANDIDATE PROFILE

    public boolean updateCandidateProfile(
            int userId, String fullName, String skills) {

        String sql = "UPDATE users SET full_name = ?, skills = ? "
                   + "WHERE user_id = ? AND role = 'CANDIDATE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, fullName);
            ps.setString(2, skills);
            ps.setInt(3, userId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to update candidate profile: " + e.getMessage(), e
            );
        }
    }

    // UPDATE CANDIDATE RESUME

    public boolean updateCandidateResume(
            int userId, String resumeFile) {

        String sql = "UPDATE users SET resume_file = ? "
                   + "WHERE user_id = ? AND role = 'CANDIDATE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, resumeFile);
            ps.setInt(2, userId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to update candidate resume: " + e.getMessage(), e
            );
        }
    }

    // GET CANDIDATE RESUME FILE

    public String getCandidateResumeFile(int userId) {

        String sql = "SELECT resume_file FROM users "
                   + "WHERE user_id = ? AND role = 'CANDIDATE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("resume_file");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to fetch candidate resume: " + e.getMessage(), e
            );
        }

        return null;
    }

    // CHANGE PASSWORD

    public boolean changePassword(
            int userId,
            String currentPassword,
            String newHashedPassword) {

        String selectSql =
                "SELECT password FROM users WHERE user_id = ?";

        String updateSql =
                "UPDATE users SET password = ? WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            try (PreparedStatement ps =
                    con.prepareStatement(selectSql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        return false;
                    }

                    String storedPassword = rs.getString("password");

                    boolean valid = PasswordUtil.verifyPassword(
                        currentPassword, storedPassword
                    );

                    if (!valid) {
                        return false;
                    }
                }
            }

            try (PreparedStatement ps =
                    con.prepareStatement(updateSql)) {

                ps.setString(1, newHashedPassword);
                ps.setInt(2, userId);

                return ps.executeUpdate() == 1;
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Unable to change password: " + e.getMessage(), e
            );
        }
    }
}
