package edu.univ.erp.domain;

public class Course {
    private int course_id;
    private String course_code;
    private String title;
    private int credits;
    private String description;
    
    public Course(int course_id, String course_code, String title, int credits, String description) {
        this.course_id = course_id;
        this.course_code = course_code;
        this.title = title;
        this.credits = credits;
        this.description = description;
    }

    public int getCourse_id() {
        return course_id;
    }

    public void setCourse_id(int course_id) {
        this.course_id = course_id;
    }

    public String getCourse_code() {
        return course_code;
    }

    public void setCourse_code(String course_code) {
        this.course_code = course_code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Course{" +
                "course_id=" + course_id +
                ", course_code='" + course_code + '\'' +
                ", title='" + title + '\'' +
                ", credits=" + credits +
                ", description='" + description + '\'' +
                '}';
    }

}
