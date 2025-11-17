package edu.univ.erp.domain;
import java.time.LocalDateTime;

public class Enrollment {
    private int enrollment_id;
    private int student_id;
    private int section_id;
    public enum status {
        ENROLLED, DROPPED, COMPLETED
    }
    private LocalDateTime enrolledDate;
    private LocalDateTime droppedDate;

    
    /**
     * Parameterized constructor to initialize all fields.
     */
    public Enrollment(int enrollment_id, int student_id, int section_id, status currentStatus,
                      LocalDateTime enrolledDate, LocalDateTime droppedDate) {
        this.enrollment_id = enrollment_id;
        this.student_id = student_id;
        this.section_id = section_id;
        this.enrolledDate = enrolledDate;
        this.droppedDate = droppedDate;
    }

    public int getEnrollment_id() {
        return enrollment_id;
    }

    public int getStudent_id() {
        return student_id;
    }

    public int getSection_id() {
        return section_id;
    }

    public LocalDateTime getEnrolledDate() {
        return enrolledDate;
    }

    public LocalDateTime getDroppedDate() {
        return droppedDate;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "enrollment_id=" + enrollment_id +
                ", student_id=" + student_id +
                ", section_id=" + section_id +
                '}';
    }

}
