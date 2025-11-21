package edu.univ.erp.auth;

public class Session {
    private static Session instance;
    private int userId;
    private String username;
    private String role;

    private Session(){

    }
    public static Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }
    public void login(int userId, String username, String role) {
        this.userId = userId;
        this.username = username;
        this.role = role;
    }
      public void logout() {
        this.userId = -1;
        this.username = null;
        this.role = null;
    }

     public boolean isLoggedIn() {
        return userId > 0;
    }
    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
    public int getUserId() { 
        return userId;
     }
    public String getUsername() { 
        return username; 
    }
    public String getRole() { 
        return role; 
    }
    
}

