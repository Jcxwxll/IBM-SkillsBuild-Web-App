package com.group13.skillsbuildapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_comments")
public class UserComment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long courseId;         // Which course is this comment about?
    private String userEmail;      // Who posted it? (Optional if you want to store or display)
    private int rating;            // Star rating, e.g. 1..5
    private String text;           // The user's written comment
    private LocalDateTime createdAt;

    public UserComment() {
    }

    // Constructors, getters, and setters:
    public UserComment(Long courseId, String userEmail, int rating, String text) {
        this.courseId = courseId;
        this.userEmail = userEmail;
        this.rating = rating;
        this.text = text;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getCourseId() {
        return courseId;
    }
    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getUserEmail() {
        return userEmail;
    }
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public int getRating() {
        return rating;
    }
    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
