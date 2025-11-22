package edu.univ.erp.service;

import edu.univ.erp.database.AdminDAO;
import edu.univ.erp.domain.Admin;
import edu.univ.erp.auth.AuthService;

public class AdminService {

    private AdminDAO adminDAO;
    private AuthService authService;

    public AdminService() {
        this.adminDAO = new AdminDAO();
        this.authService = new AuthService();
    }

    public Admin getAdmin(int userId) {
        return adminDAO.getAdminByUserId(userId);
    }

    public boolean updateAdmin(Admin admin) {
        return adminDAO.updateAdmin(admin);
    }

    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        return authService.changePassword(userId, oldPassword, newPassword);
    }
}
