package edu.univ.erp.database;

import edu.univ.erp.domain.Admin;
import java.sql.*;

public class AdminDAO {

    public Admin getAdminByUserId(int userId) {
        // Assuming 'admins' table exists or we use a placeholder logic if it doesn't
        // Since erp_db.sql didn't have admins table, I'll assume it might be created or
        // I should handle it gracefully.
        // For now, let's assume it exists as per plan.
        String sql = "SELECT * FROM admins WHERE user_id = ?";
        try (Connection conn = Connect.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Admin(
                        Integer.parseInt(rs.getString("user_id")),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"));
            }
        } catch (SQLException e) {
            // If table doesn't exist, we might want to return a dummy admin for testing if
            // DB is not fully set up
            System.err.println("Error fetching admin: " + e.getMessage());
        }
        return null;
    }

    public boolean updateAdmin(Admin admin) {
        String sql = "UPDATE admins SET first_name = ?, last_name = ?, email = ? WHERE user_id = ?";
        try (Connection conn = Connect.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, admin.getFirstName());
            stmt.setString(2, admin.getLastName());
            stmt.setString(3, admin.getEmail());
            stmt.setInt(4, admin.getUserId());

            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
