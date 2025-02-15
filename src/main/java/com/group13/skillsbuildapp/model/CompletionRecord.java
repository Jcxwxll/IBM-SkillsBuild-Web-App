package com.group13.skillsbuildapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "completion_record")
public class CompletionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "completion_date")
    private LocalDateTime completionDate;

    // Course ID as a 5-digit number (Integer)
    @Column(name = "course_id")
    private Integer courseId;

    // Student ID as a 9-digit number (Long)
    @Column(name = "student_id")
    private Long studentId;

    public CompletionRecord() {
    }

    public CompletionRecord(Long studentId, Integer courseId, LocalDateTime completionDate) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.completionDate = completionDate;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public LocalDateTime getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(LocalDateTime completionDate) {
        this.completionDate = completionDate;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
}
