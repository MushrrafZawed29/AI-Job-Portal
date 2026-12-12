
package com.jobportal.dao;

import com.jobportal.model.User;
import com.jobportal.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class CandidateDAO {

    // GET ALL CANDIDATES

    public List<User> getAllCandidates() {

        List<User> candidates = new ArrayList<>();

        String sql = "SELECT user_id, full_name, email, role, skills "
                   + "FROM users "
                   + "WHERE role = 'CANDIDATE' "
                   + "ORDER BY user_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
                user.setSkills(rs.getString("skills"));

                candidates.add(user);
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Unable to fetch candidates: " + e.getMessage(), e
            );
        }

        return candidates;
    }

    // SEARCH CANDIDATES BY NAME OR SKILLS

    public List<User> searchCandidates(String keyword) {

        List<User> candidates = new ArrayList<>();

        String sql = "SELECT user_id, full_name, email, role, skills "
                   + "FROM users "
                   + "WHERE role = 'CANDIDATE' "
                   + "AND (full_name LIKE ? OR skills LIKE ?) "
                   + "ORDER BY user_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String searchKeyword = "%" + keyword.trim() + "%";

            ps.setString(1, searchKeyword);
            ps.setString(2, searchKeyword);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    User user = new User();

                    user.setUserId(rs.getInt("user_id"));
                    user.setFullName(rs.getString("full_name"));
                    user.setEmail(rs.getString("email"));
                    user.setRole(rs.getString("role"));
                    user.setSkills(rs.getString("skills"));

                    candidates.add(user);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Unable to search candidates: " + e.getMessage(), e
            );
        }

        return candidates;
    }
}
