package edu.univ.erp.domain;

public class Student {
    private int user_id;
    private String roll_no;
    private String first_name;
    private String last_name;
    private String email;
    private String program;
    private int year;
    
    
    public Student(int user_id, String roll_no, String first_name, String last_name,
                   String email, String program, int year) {
        this.user_id = user_id;
        this.roll_no = roll_no;
        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
        this.program = program;
        this.year = year;
    }
    public Student(int user_id, String roll_no, String program, int year,String email) {
        this(user_id, roll_no, "", "", email, program, year);
    }
    public int getUserId() {
        return user_id;
    }

    public String getRollNo() {
        return roll_no;
    }

    public String getFirstName() {
        return first_name;
    }

    public String getLastName() {
        return last_name;
    }

    public String getEmail() {
        return email;
    }

    public String getProgram() {
        return program;
    }

    public int getYear() {
        return year;
    }
    @Override
    public String toString() {
        return "Student{rollNo='" + roll_no + "', program='" + program + "'}";
    }
    
}
