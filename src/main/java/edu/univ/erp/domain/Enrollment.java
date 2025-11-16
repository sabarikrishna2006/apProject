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

    
}
