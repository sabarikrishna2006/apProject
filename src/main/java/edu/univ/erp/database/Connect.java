package edu.univ.erp.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Connect {
    private static final String AUTH_DB_URL = "jdbc:mysql://localhost:3306/auth_db";
    private static final String ERP_DB_URL  = "jdbc:mysql://localhost:3306/erp_db";
    private static final String USER       = "root";
    private static final String PASSWORD   = "Sabari_2006";

    private static volatile Connect instance;

    private Connect() {
        
    }

    public static Connect getInstance() {
        if (instance == null) {
            synchronized (Connect.class) {
                if (instance == null) {
                    instance = new Connect();
                }
            }
        }
        return instance;
    }

    public Connection getAuthConnection() throws SQLException {
        return DriverManager.getConnection(AUTH_DB_URL, USER, PASSWORD);
    }

    public Connection getERPConnection() throws SQLException {
        return DriverManager.getConnection(ERP_DB_URL, USER, PASSWORD);
    }

    
    public boolean testConnect() {
        try (Connection auth = getAuthConnection(); Connection erp = getERPConnection()) {
            return auth != null && erp != null;
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return false;
        }
    }
}
