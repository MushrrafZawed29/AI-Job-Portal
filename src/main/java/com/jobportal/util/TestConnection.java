
package com.jobportal.util;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {

            if (con != null) {
                System.out.println("Connection Test PASSED!");
            }

        } catch (SQLException e) {
            System.out.println("Connection Test FAILED!");
            e.printStackTrace();
        }
    }
}
