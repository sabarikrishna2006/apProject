package edu.univ.erp.domain;

import java.time.LocalTime;

public class Section {
    private int section_id;
    private int course_id;
    private int instructor_id;
    private String semester;
    private int year;
    private LocalTime day_time; // converted from string if provided
    private String room;
    private int capacity;
    private int enrolled_count;

    public Section(int section_id, int course_id, int instructor_id, String semester, int year,
                   LocalTime day_time, String room, int capacity, int enrolled_count) {
        this.section_id = section_id;
        this.course_id = course_id;
        this.instructor_id = instructor_id;
        this.semester = semester;
        this.year = year;
        this.day_time = day_time;
        this.room = room;
        this.capacity = capacity;
        this.enrolled_count = enrolled_count;
    }

   
    public Section(int section_id, int course_id, int instructor_id, String semester, int year,
                   String dayTime, String room, int capacity, int enrolled_count) {
        this(section_id, course_id, instructor_id, semester, year,
             dayTime != null ? LocalTime.parse(dayTime) : null, room, capacity, enrolled_count);
    }

    public int getSectionId() { return section_id; }
    public int getCourseId() { return course_id; }
    public int getInstructorId() { return instructor_id; }
    public String getSemester() { return semester; }
    public int getYear() { return year; }
    public LocalTime getDayTime() { return day_time; }
    public String getRoom() { return room; }
    public int getCapacity() { return capacity; }
    public int getEnrolledCount() { return enrolled_count; }
}
