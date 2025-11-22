package edu.univ.erp.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import edu.univ.erp.domain.Course;

public class CourseDAO {
    public int createCourse(Course course) {
        // Schema currently lacks description; ignore it if absent.
        String sqlWithDesc = "INSERT INTO courses (course_code, title, credits, description) VALUES (?, ?, ?, ?)";
        String sqlNoDesc   = "INSERT INTO courses (course_code, title, credits) VALUES (?, ?, ?)";
        try (Connection conn = Connect.getInstance().getERPConnection()) {
            // Try with description, fallback if column missing.
            try (PreparedStatement ps = conn.prepareStatement(sqlWithDesc, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, course.getCourse_code());
                ps.setString(2, course.getTitle());
                ps.setInt(3, course.getCredits());
                ps.setString(4, course.getDescription());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
                return 0;
            } catch (SQLException e) {
                // Fallback if description column not found
                try (PreparedStatement ps = conn.prepareStatement(sqlNoDesc, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, course.getCourse_code());
                    ps.setString(2, course.getTitle());
                    ps.setInt(3, course.getCredits());
                    ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (rs.next()) return rs.getInt(1);
                    }
                }
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("CourseDAO.createCourse error: " + e.getMessage());
            return 0;
        }
    }
}
