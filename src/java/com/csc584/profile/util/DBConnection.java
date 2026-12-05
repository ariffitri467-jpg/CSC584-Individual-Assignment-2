package com.csc584.profile.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates JDBC connections to StudentProfilesDB.
 * Change USER / PASSWORD below to match your own MySQL installation.
 */
public final class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/StudentProfilesDB"
            + "?useSSL=false&allowPublicKeyRetrieval=true"
            + "&useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";   // <-- your MySQL password

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        loadDriver();
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /** Supports both Connector/J 8.x (cj) and 5.x (old class name). */
    private static void loadDriver() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e1) {
            try {
                Class.forName("com.mysql.jdbc.Driver");
            } catch (ClassNotFoundException e2) {
                throw new SQLException("MySQL JDBC driver not found. "
                        + "Add mysql-connector-java.jar to the project libraries.", e2);
            }
        }
    }
}
