package edu.univ.erp.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Types;

import edu.univ.erp.domain.Section;

public class SectionDAO {
    public int createSection(Section section) {
        String sql = "INSERT INTO sections (course_id, instructor_id, day_time, room, capacity, semester, year) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Connect.getInstance().getERPConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, section.getCourseId());
            ps.setInt(2, section.getInstructorId());
            if (section.getDayTime() != null) {
                ps.setTime(3, Time.valueOf(section.getDayTime()));
            } else {
                ps.setNull(3, Types.TIME);
            }
            ps.setString(4, section.getRoom());
            ps.setInt(5, section.getCapacity());
            ps.setInt(6, Integer.parseInt(section.getSemester()));
            ps.setInt(7, section.getYear());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
            return 0;
        } catch (SQLException e) {
            System.err.println("SectionDAO.createSection error: " + e.getMessage());
            return 0;
        }
    }
}
