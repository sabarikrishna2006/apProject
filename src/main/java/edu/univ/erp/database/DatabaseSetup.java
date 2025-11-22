package edu.univ.erp.database;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseSetup {
    public static void main(String[] args) {
        createNotificationsTable();
    }

    public static void createNotificationsTable() {
        String sql = "CREATE TABLE IF NOT EXISTS notifications (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "title VARCHAR(100) NOT NULL, " +
                "message TEXT NOT NULL, " +
                "recipient_type ENUM('ALL', 'STUDENT', 'INSTRUCTOR') NOT NULL, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "created_by VARCHAR(50)" +
                ")";

        try (Connection conn = Connect.getConnection();
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Notifications table created successfully (or already exists).");
        } catch (SQLException e) {
            System.err.println("Error creating notifications table:");
            e.printStackTrace();
        }
    }
}
