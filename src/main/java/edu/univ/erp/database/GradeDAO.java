package edu.univ.erp.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GradeDAO {
    private static final Logger logger = Logger.getLogger(GradeDAO.class.getName());
    private static final String ERP_DB_URL = "jdbc:mysql://localhost:3306/erp_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Sabari_2006";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(ERP_DB_URL, USER, PASSWORD);
    }

    // Save or update a component score for an enrollment.
    public boolean saveGrade(int enrollmentId, String component, double score, double maxScore) {
        String updateSql = "UPDATE grades SET score = ?, max_score = ? WHERE enrollment_id = ? AND component = ?";
        String insertSql = "INSERT INTO grades (enrollment_id, component, score, max_score) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                ps.setDouble(1, score);
                ps.setDouble(2, maxScore);
                ps.setInt(3, enrollmentId);
                ps.setString(4, component);
                int updated = ps.executeUpdate();
                if (updated > 0) return true;
            }
            try (PreparedStatement ps2 = conn.prepareStatement(insertSql)) {
                ps2.setInt(1, enrollmentId);
                ps2.setString(2, component);
                ps2.setDouble(3, score);
                ps2.setDouble(4, maxScore);
                int inserted = ps2.executeUpdate();
                return inserted > 0;
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error saving grade", e);
            return false;
        }
    }

    // Retrieve a component score (normalized to percentage or raw as stored).
    public Double getScore(int enrollmentId, String component) {
        String sql = "SELECT score, max_score FROM grades WHERE enrollment_id = ? AND component = ? LIMIT 1";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, enrollmentId);
            ps.setString(2, component);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    double score = rs.getDouble("score");
                    double max = rs.getDouble("max_score");
                    if (max > 0) {
                        // Return percentage (0-100)
                        return (score / max) * 100.0;
                    } else {
                        return score;
                    }
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error reading grade", e);
        }
        return null;
    }

    // Save final letter grade into enrollments.final_grade (best-effort)
    public boolean saveFinalGrade(int enrollmentId, String letterGrade) {
        String sql = "UPDATE enrollments SET final_grade = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, letterGrade);
            ps.setInt(2, enrollmentId);
            int updated = ps.executeUpdate();
            return updated > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error saving final grade", e);
            return false;
        }
    }
}
