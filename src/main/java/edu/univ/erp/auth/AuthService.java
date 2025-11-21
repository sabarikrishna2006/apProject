package edu.univ.erp.auth;

import org.mindrot.jbcrypt.BCrypt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;


public class AuthService {
    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private static final int MAX_FAILED_ATTEMPTS = 5;
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/auth_db";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASS = "Sabari_2006";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
    }

    public boolean createUser(String username, String password, String role) {
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));
        String sql = "INSERT INTO users (username, password_hash, role, failed_attempts, status) VALUES (?, ?, ?, 0, 'ACTIVE')";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, hashedPassword);
            pstmt.setString(3, role);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            log.error("Error creating user {}: {}", username, e.getMessage(), e);
            return false;
        }
    }

  
    public boolean authenticateUser(String username, String password) {
        String selectSql = "SELECT user_id, password_hash, role, failed_attempts, status FROM users WHERE username = ? FOR UPDATE";
        String updateSql = "UPDATE users SET failed_attempts = ?, status = ? WHERE username = ?";

        try (Connection conn = getConnection()) {
            boolean origAuto = conn.getAutoCommit();
            try {
                conn.setAutoCommit(false);
                try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
                    ps.setString(1, username);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            log.info("User not found: {}", username);
                            conn.rollback();
                            return false;
                        }
                        int userId = rs.getInt("user_id");
                        String storedHash = rs.getString("password_hash");
                        String role = rs.getString("role");
                        int failedAttempts = rs.getInt("failed_attempts");
                        String status = rs.getString("status");

                        if ("LOCKED".equalsIgnoreCase(status)) {
                            log.warn("Login attempt for locked account: {}", username);
                            conn.rollback();
                            return false;
                        }

                        if (BCrypt.checkpw(password, storedHash)) {
                            // success: reset failed attempts and update last_login
                            try (PreparedStatement ups = conn.prepareStatement(updateSql)) {
                                ups.setInt(1, 0);
                                ups.setString(2, "ACTIVE");
                                ups.setString(3, username);
                                ups.executeUpdate();
                            }
                            try (PreparedStatement last = conn.prepareStatement("UPDATE users SET last_login = NOW() WHERE username = ?")) {
                                last.setString(1, username);
                                last.executeUpdate();
                            }
                            conn.commit();
                            Session.getInstance().login(userId, username, role);
                            log.info("User {} logged in successfully (id={})", username, userId);
                            return true;
                        } else {
                            // failed attempt: increment and possibly lock
                            failedAttempts++;
                            String newStatus = failedAttempts >= MAX_FAILED_ATTEMPTS ? "LOCKED" : status;
                            try (PreparedStatement ups = conn.prepareStatement(updateSql)) {
                                ups.setInt(1, failedAttempts);
                                ups.setString(2, newStatus);
                                ups.setString(3, username);
                                ups.executeUpdate();
                            }
                            conn.commit();
                            log.warn("Invalid credentials for {}. Attempt {} of {}", username, failedAttempts, MAX_FAILED_ATTEMPTS);
                            return false;
                        }
                    }
                }
            } catch (SQLException ex) {
                try { conn.rollback(); } catch (SQLException ignore) {}
                throw ex;
            } finally {
                try { conn.setAutoCommit(origAuto); } catch (SQLException ignore) {}
            }
        } catch (SQLException e) {
            log.error("Error authenticating user {}: {}", username, e.getMessage(), e);
            return false;
        }
    }

    private void updateLogin(String username) throws SQLException {
        String update = "UPDATE users SET last_login = NOW(), failed_attempts = 0 WHERE username = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(update)) {
            stmt.setString(1, username);
            stmt.executeUpdate();
        } catch (SQLException e) {
            log.error("Error updating last login: {}", e.getMessage(), e);
        }
    }

    public void logout() {
        Session.getInstance().logout();
    }

    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        String select = "SELECT password_hash FROM users WHERE user_id = ?";
        String update = "UPDATE users SET password_hash = ? WHERE user_id = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(select)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return false; // user not found
                String storedHash = rs.getString("password_hash");
                if (!BCrypt.checkpw(oldPassword, storedHash)) return false; // old doesn't match
            }
            // optionally validate newPassword strength here
            String newHash = BCrypt.hashpw(newPassword, BCrypt.gensalt(12));
            try (PreparedStatement ups = getConnection().prepareStatement(update)) {
                ups.setString(1, newHash);
                ups.setInt(2, userId);
                return ups.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            log.error("Error changing password for userId {}: {}", userId, e.getMessage(), e);
            return false;
        }
    }

    public boolean updateFailedAttempts(String username, int attempts) {
        String update = "UPDATE users SET failed_attempts = ?, status = ? WHERE username = ?";
        try (Connection conn = getConnection(); PreparedStatement ups = conn.prepareStatement(update)) {
            String newStatus = attempts >= MAX_FAILED_ATTEMPTS ? "LOCKED" : "ACTIVE";
            ups.setInt(1, attempts);
            ups.setString(2, newStatus);
            ups.setString(3, username);
            return ups.executeUpdate() > 0;
        } catch (SQLException e) {
            log.error("Error updating failed attempts for {}: {}", username, e.getMessage(), e);
            return false;
        }
    }
}
