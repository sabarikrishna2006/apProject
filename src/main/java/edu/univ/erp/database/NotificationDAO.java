package edu.univ.erp.database;

import edu.univ.erp.domain.Notification;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotificationDAO {

    public boolean createNotification(Notification notification) {
        String sql = "INSERT INTO notifications (title, message, recipient_type, created_by) VALUES (?, ?, ?, ?)";
        try (Connection conn = Connect.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, notification.getTitle());
            stmt.setString(2, notification.getMessage());
            stmt.setString(3, notification.getRecipientType());
            stmt.setString(4, notification.getCreatedBy());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Notification> getNotificationsFor(String userRole) {
        List<Notification> list = new ArrayList<>();
        // Fetch notifications for "ALL" or specific role
        String sql = "SELECT * FROM notifications WHERE recipient_type = 'ALL' OR recipient_type = ? ORDER BY created_at DESC";

        try (Connection conn = Connect.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, userRole); // "STUDENT" or "INSTRUCTOR"

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new Notification(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("message"),
                            rs.getString("recipient_type"),
                            rs.getTimestamp("created_at"),
                            rs.getString("created_by")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Notification> getAllNotifications() {
        List<Notification> list = new ArrayList<>();
        String sql = "SELECT * FROM notifications ORDER BY created_at DESC";

        try (Connection conn = Connect.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Notification(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("message"),
                        rs.getString("recipient_type"),
                        rs.getTimestamp("created_at"),
                        rs.getString("created_by")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
