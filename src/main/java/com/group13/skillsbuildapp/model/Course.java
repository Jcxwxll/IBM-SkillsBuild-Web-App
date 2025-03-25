package com.group13.skillsbuildapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // e.g., "Introduction to AI"

    @Column(nullable = false)
    private String url;  // Link to SkillsBuild page

    @Column(length = 500)
    private String description; // Additional info about the course

    @Column(nullable = false)
    private String category;    // e.g., "AI & Machine Learning"

    @Column(nullable = false)
    private String difficulty;  // e.g., "Beginner", "Intermediate", "Advanced"

    @Column(name = "click_count", nullable = false)
    private int clickCount = 0; // Provide a default

    // No-arg constructor (JPA requirement)
    public Course() {
    }

    // Five-arg constructor that defaults clickCount
    public Course(String name,
                  String url,
                  String description,
                  String category,
                  String difficulty) {
        this.name = name;
        this.url = url;
        this.description = description;
        this.category = category;
        this.difficulty = difficulty;
        this.clickCount = 0; // default
    }

    // Getters / Setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public String getDifficulty() {
        return difficulty;
    }
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public int getClickCount() {
        return clickCount;
    }
    public void setClickCount(int clickCount) {
        this.clickCount = clickCount;
    }
}
