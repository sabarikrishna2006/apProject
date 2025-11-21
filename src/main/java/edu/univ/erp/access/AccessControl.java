package edu.univ.erp.access;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import edu.univ.erp.auth.Session;

public class AccessControl {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/auth_db";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASS = "Sabari_2006";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
    }
    
    // Check if maintenance mode is ON
    public static boolean isMaintenanceMode() {
        String sql = "SELECT setting_value FROM settings WHERE setting_key = 'maintenance_mode' LIMIT 1";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            
            if (rs.next()) {
                String v = rs.getString("setting_value");
                return "true".equalsIgnoreCase(v) || "1".equals(v);
            }
            
        } catch (SQLException e) {
            System.err.println("Error checking maintenance mode: " + e.getMessage());
        }
        
        return false;
    }
    
    // Check if user can modify data (not in maintenance unless admin)
    public static boolean canModifyData() {
        Session session = Session.getInstance();
        
        if (!session.isLoggedIn()) {
            return false;
        }
        
        // Admins can always modify
        if (session.isAdmin()) {
            return true;
        }
        
        // Others cannot modify during maintenance
        return !isMaintenanceMode();
    }
    
    // Check if instructor owns a section
    public static boolean instructorOwnsSection(int instructorId, int sectionId) {
        String sql = "SELECT COUNT(*) as count FROM sections WHERE section_id = ? AND instructor_id = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, sectionId);
            stmt.setInt(2, instructorId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("Error checking section ownership: " + e.getMessage());
        }
        
        return false;
    }
    
    // Check if student is enrolled in a section
    public static boolean studentEnrolledInSection(int studentId, int sectionId) {
        String sql = "SELECT COUNT(*) as count FROM enrollments WHERE student_id = ? AND section_id = ? AND status = 'ENROLLED'";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, studentId);
            stmt.setInt(2, sectionId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("Error checking enrollment: " + e.getMessage());
        }
        
        return false;
    }
}