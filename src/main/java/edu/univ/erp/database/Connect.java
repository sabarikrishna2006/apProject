package edu.univ.erp.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connect {
    private static final String AUTH_DB_URL = "jdbc:mysql://localhost:3306/auth_db";
    private static final String ERP_DB_URL = "jdbc:mysql://localhost:3306/erp_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Sabari_2006";

    public static Connection getConnection() throws java.sql.SQLException {
        return DriverManager.getConnection(ERP_DB_URL, USER, PASSWORD);
    }

    public static boolean testConnect() {
        try (Connection auth = DriverManager.getConnection(AUTH_DB_URL, USER, PASSWORD);
                Connection erp = DriverManager.getConnection(ERP_DB_URL, USER, PASSWORD)) {
            return auth != null && erp != null;
        } catch (Exception e) {
            System.err.println("Database connection failed");
            return false;
        }
    }
}
