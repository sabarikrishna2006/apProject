package edu.univ.erp.service;

import edu.univ.erp.database.InstructorDAO;
import edu.univ.erp.domain.Instructor;
import edu.univ.erp.auth.AuthService;

public class InstructorService {

    private InstructorDAO instructorDAO;
    private AuthService authService;

    public InstructorService() {
        this.instructorDAO = new InstructorDAO();
        this.authService = new AuthService();
    }

    public Instructor getInstructor(int userId) {
        return instructorDAO.getInstructorByUserId(userId);
    }

    public boolean updateInstructor(Instructor instructor) {
        return instructorDAO.updateInstructor(instructor);
    }

    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        return authService.changePassword(userId, oldPassword, newPassword);
    }
}
