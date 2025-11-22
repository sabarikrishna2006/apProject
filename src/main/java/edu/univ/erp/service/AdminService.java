package edu.univ.erp.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import edu.univ.erp.auth.AuthService;
import edu.univ.erp.auth.Session;
import edu.univ.erp.database.StudentDAO;
import edu.univ.erp.database.Connect;
import edu.univ.erp.database.CourseDAO;
import edu.univ.erp.database.InstructorDAO;
import edu.univ.erp.database.SectionDAO;
import edu.univ.erp.domain.Course;
import edu.univ.erp.domain.Instructor;
import edu.univ.erp.domain.Section;
import edu.univ.erp.domain.Student;

public class AdminService {
    
    private AuthService authService = new AuthService();
    private StudentDAO studentDAO = new StudentDAO();
    private InstructorDAO instructorDAO = new InstructorDAO();
    private CourseDAO courseDAO = new CourseDAO();
    private SectionDAO sectionDAO = new SectionDAO();
    
    public static class OperationResult {
        public boolean success;
        public String message;
        public int generatedId; // For newly created entities
        
        public OperationResult(boolean success, String message) {
            this.success = success;
            this.message = message;
            this.generatedId = -1;
        }
        
        public OperationResult(boolean success, String message, int generatedId) {
            this.success = success;
            this.message = message;
            this.generatedId = generatedId;
        }
    }
    
    // Check if current user is admin
    private boolean isAdmin() {
        return Session.getInstance().isAdmin();
    }
    
    public OperationResult createStudent(String username, String password, String rollNo, String program, int year, String email) {
        if (!isAdmin()) {
            return new OperationResult(false, "Only admins can create users.");
        }
        
        try {
            boolean userCreated = authService.createUser(username, password, "STUDENT");
            
            if (!userCreated) {
                return new OperationResult(false, "Failed to create user account. Username may already exist.");
            }
            
            int userId = getUserIdByUsername(username);
            
            if (userId == -1) {
                return new OperationResult(false, "User created but failed to retrieve user ID.");
            }
            
            Student student = new Student(userId, rollNo, program, year, email);
            boolean profileCreated = studentDAO.createStudent(student);
            
            if (!profileCreated) {
                return new OperationResult(false, "User account created but failed to create student profile.");
            }
            
            return new OperationResult(true, "Student created successfully.", userId);
            
        } catch (Exception e) {
            return new OperationResult(false, "Error creating student: " + e.getMessage());
        }
    }
    
    public OperationResult createInstructor(String username, String password, String department, String email) {
        if (!isAdmin()) {
            return new OperationResult(false, "Only admins can create users.");
        }
        
        try {
            boolean userCreated = authService.createUser(username, password, "INSTRUCTOR");
            
            if (!userCreated) {
                return new OperationResult(false, "Failed to create user account.");
            }
            
            int userId = getUserIdByUsername(username);
            
            if (userId == -1) {
                return new OperationResult(false, "User created but failed to retrieve user ID.");
            }
            
            Instructor instructor = new Instructor(userId, department, email);
            boolean profileCreated = instructorDAO.createInstructor(instructor);
            
            if (!profileCreated) {
                return new OperationResult(false, "User account created but failed to create instructor profile.");
            }
            
            return new OperationResult(true, "Instructor created successfully.", userId);
            
        } catch (Exception e) {
            return new OperationResult(false, "Error creating instructor: " + e.getMessage());
        }
    }
    
    public OperationResult createCourse(String code, String title, int credits, String description) {
        if (!isAdmin()) {
            return new OperationResult(false, "Only admins can create courses.");
        }
        
        if (credits <= 0) {
            return new OperationResult(false, "Credits must be positive.");
        }
        
        Course course = new Course(0, code, title, credits, description);
        int courseId = courseDAO.createCourse(course);
        
        if (courseId > 0) {
            return new OperationResult(true, "Course created successfully.", courseId);
        } else {
            return new OperationResult(false, "Failed to create course. Course code may already exist.");
        }
    }
    
    public OperationResult createSection(int courseId, int instructorId, String semester, int year, String dayTime, String room, int capacity) {
        if (!isAdmin()) {
            return new OperationResult(false, "Only admins can create sections.");
        }
        
        if (capacity <= 0) {
            return new OperationResult(false, "Capacity must be positive.");
        }
        
        Section section = new Section(0, courseId, instructorId, semester, year, dayTime, room, capacity, 0);
        int sectionId = sectionDAO.createSection(section);
        
        if (sectionId > 0) {
            return new OperationResult(true, "Section created successfully.", sectionId);
        } else {
            return new OperationResult(false, "Failed to create section.");
        }
    }
    
    public OperationResult toggleMaintenanceMode() {
        if (!isAdmin()) {
            return new OperationResult(false, "Only admins can toggle maintenance mode.");
        }
        
        try (Connection conn = Connect.getInstance().getERPConnection()) {
            String selectSql = "SELECT setting_value FROM settings WHERE setting_key = 'maintenance_mode'";
            Statement selectStmt = conn.createStatement();
            ResultSet rs = selectStmt.executeQuery(selectSql);
            
            boolean currentState = false;
            if (rs.next()) {
                currentState = "true".equalsIgnoreCase(rs.getString("setting_value"));
            }
            
            boolean newState = !currentState;
            String updateSql = "UPDATE settings SET setting_value = ? WHERE setting_key = 'maintenance_mode'";
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setString(1, String.valueOf(newState));
            updateStmt.executeUpdate();
            
            String message = newState ? "Maintenance mode is now ON" : "Maintenance mode is now OFF";
            return new OperationResult(true, message);
            
        } catch (SQLException e) {
            return new OperationResult(false, "Failed to toggle maintenance mode: " + e.getMessage());
        }
    }

    // Helper to fetch user_id from auth DB after creation
    private int getUserIdByUsername(String username) {
        String sql = "SELECT user_id FROM users WHERE username = ?";
        try (Connection conn = Connect.getInstance().getAuthConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("user_id");
                }
            }
        } catch (SQLException e) {
            // Silent failure returns -1 to indicate not found/error
        }
        return -1;
    }
}
