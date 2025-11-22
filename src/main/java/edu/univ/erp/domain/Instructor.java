package edu.univ.erp.domain;

public class Instructor {
    private int user_id;
    private String first_name;
    private String last_name;
    private String department;
    private String email;

    public Instructor(int user_id, String first_name, String last_name, String department, String email) {
        this.user_id = user_id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.department = department;
        this.email = email;
    }

   
    public Instructor(int user_id, String department, String email) {
        this(user_id, "", "", department, email);
    }

    public int getUserId() { return user_id; }
    public String getFirstName() { return first_name; }
    public String getLastName() { return last_name; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
}
