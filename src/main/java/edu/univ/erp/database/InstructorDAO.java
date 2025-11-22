package edu.univ.erp.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import edu.univ.erp.domain.Instructor;

public class InstructorDAO {
    public boolean createInstructor(Instructor instructor) {
        String sql = "INSERT INTO instructors (user_id, first_name, last_name, department, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Connect.getInstance().getERPConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, instructor.getUserId());
            ps.setString(2, instructor.getFirstName());
            ps.setString(3, instructor.getLastName());
            ps.setString(4, instructor.getDepartment());
            ps.setString(5, instructor.getEmail());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("InstructorDAO.createInstructor error: " + e.getMessage());
            return false;
        }
    }
}
