package edu.univ.erp.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class StudentService {
	private static final Logger log = Logger.getLogger(StudentService.class.getName());
	private static final String ERP_DB_URL = "jdbc:mysql://localhost:3306/erp_db";
	private static final String USER = "root";
	private static final String PASSWORD = "Sabari_2006";

	private Connection getConnection() throws SQLException {
		return DriverManager.getConnection(ERP_DB_URL, USER, PASSWORD);
	}

	/**
	 * Register a student for a section safely under concurrency.
	 * Returns true if registration succeeded, false otherwise.
	 */
	public boolean registerForSection(int studentId, int sectionId) {
		// Check maintenance mode
		if (isMaintenanceMode()) {
			log.warning("Attempt to register while system in maintenance mode");
			return false;
		}

		String selectSection = "SELECT capacity, enrolled_count FROM sections WHERE section_id = ? FOR UPDATE";
		String checkEnrollment = "SELECT 1 FROM enrollments WHERE student_id = ? AND section_id = ? AND status = 'ENROLLED'";
		String insertEnrollment = "INSERT INTO enrollments (student_id, section_id, status) VALUES (?, ?, 'ENROLLED')";
		String updateSection = "UPDATE sections SET enrolled_count = enrolled_count + 1 WHERE section_id = ?";

		try (Connection conn = getConnection()) {
			conn.setAutoCommit(false);
			try (PreparedStatement psSection = conn.prepareStatement(selectSection)) {
				psSection.setInt(1, sectionId);
				try (ResultSet rs = psSection.executeQuery()) {
					if (!rs.next()) {
						conn.rollback();
						log.info("Section not found: " + sectionId);
						return false;
					}
					int capacity = rs.getInt("capacity");
					int enrolled = rs.getInt("enrolled_count");
					if (enrolled >= capacity) {
						conn.rollback();
						log.info("Section full: " + sectionId);
						return false;
					}
				}
			}

			// check duplicate enrollment within same transaction
			try (PreparedStatement psCheck = conn.prepareStatement(checkEnrollment)) {
				psCheck.setInt(1, studentId);
				psCheck.setInt(2, sectionId);
				try (ResultSet rs = psCheck.executeQuery()) {
					if (rs.next()) {
						conn.rollback();
						log.info("Student already enrolled: " + studentId + " in " + sectionId);
						return false;
					}
				}
			}

			// perform insert and update
			try (PreparedStatement psIns = conn.prepareStatement(insertEnrollment);
					PreparedStatement psUpd = conn.prepareStatement(updateSection)) {
				psIns.setInt(1, studentId);
				psIns.setInt(2, sectionId);
				psIns.executeUpdate();

				psUpd.setInt(1, sectionId);
				psUpd.executeUpdate();
			}

			conn.commit();
			log.info("Student " + studentId + " registered for section " + sectionId);
			return true;
		} catch (SQLException e) {
			log.log(Level.SEVERE, "Registration failed: " + e.getMessage(), e);
			return false;
		}
	}

	/**
	 * Drop a student's enrollment and decrement
	 */
	public boolean dropSection(int studentId, int sectionId) {
		if (isMaintenanceMode()) {
			log.warning("Attempt to drop while system in maintenance mode");
			return false;
		}

		String selectEnrollment = "SELECT 1 FROM enrollments WHERE student_id = ? AND section_id = ? AND status = 'ENROLLED' FOR UPDATE";
		String deleteEnrollment = "DELETE FROM enrollments WHERE student_id = ? AND section_id = ? AND status = 'ENROLLED'";
		String decQuery = "UPDATE sections SET enrolled_count = enrolled_count - 1 WHERE section_id = ? AND enrolled_count > 0";

		try (Connection conn = getConnection()) {
			conn.setAutoCommit(false);

			try (PreparedStatement psSel = conn.prepareStatement(selectEnrollment)) {
				psSel.setInt(1, studentId);
				psSel.setInt(2, sectionId);
				try (ResultSet rs = psSel.executeQuery()) {
					if (!rs.next()) {
						conn.rollback();
						log.info("No enrollment found for student " + studentId + " in section " + sectionId);
						return false;
					}
				}
			}

			try (PreparedStatement psDel = conn.prepareStatement(deleteEnrollment)) {
				psDel.setInt(1, studentId);
				psDel.setInt(2, sectionId);
				int deleted = psDel.executeUpdate();
				if (deleted == 0) {
					conn.rollback();
					log.warning("Delete returned 0 rows for student " + studentId + " section " + sectionId);
					return false;
				}
			}

			try (PreparedStatement psDec = conn.prepareStatement(decQuery)) {
				psDec.setInt(1, sectionId);
				psDec.executeUpdate();
			}

			conn.commit();
			log.info("Student " + studentId + " dropped from section " + sectionId);
			return true;
		} catch (SQLException e) {
			log.log(Level.SEVERE, "Drop failed: " + e.getMessage(), e);
			return false;
		}
	}

	private boolean isMaintenanceMode() {
		String query = "SELECT setting_value FROM settings WHERE setting_key = 'maintenance_mode'";
		try (Connection conn = getConnection();
				PreparedStatement stmt = conn.prepareStatement(query);
				ResultSet rs = stmt.executeQuery()) {
			if (rs.next()) {
				return "true".equals(rs.getString("setting_value"));
			}
		} catch (SQLException e) {
			log.log(Level.WARNING, "Failed to read maintenance mode: " + e.getMessage(), e);
		}
		return false;
	}

	private boolean hasCapacity(int sectionId) {
		// kept for compatibility but not used by registerForSection (atomic path is
		// preferred)
		String query = "SELECT capacity, enrolled_count FROM sections WHERE section_id = ?";
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
			stmt.setInt(1, sectionId);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					int capacity = rs.getInt("capacity");
					int enrolled = rs.getInt("enrolled_count");
					return enrolled < capacity;
				}
			}
		} catch (SQLException e) {
			log.log(Level.WARNING, "hasCapacity check failed: " + e.getMessage(), e);
		}
		return false;
	}

	private boolean isAlreadyEnrolled(int studentId, int sectionId) {
		String query = "SELECT 1 FROM enrollments WHERE student_id = ? AND section_id = ? AND status = 'ENROLLED'";
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
			stmt.setInt(1, studentId);
			stmt.setInt(2, sectionId);
			try (ResultSet rs = stmt.executeQuery()) {
				return rs.next();
			}
		} catch (SQLException e) {
			log.log(Level.WARNING, "isAlreadyEnrolled failed: " + e.getMessage(), e);
		}
		return false;
	}

	public boolean updateStudent(edu.univ.erp.domain.Student student) {
		edu.univ.erp.database.StudentDAO dao = new edu.univ.erp.database.StudentDAO();
		return dao.updateStudent(student);
	}

	public boolean changePassword(int userId, String oldPassword, String newPassword) {
		edu.univ.erp.auth.AuthService authService = new edu.univ.erp.auth.AuthService();
		return authService.changePassword(userId, oldPassword, newPassword);
	}

}
