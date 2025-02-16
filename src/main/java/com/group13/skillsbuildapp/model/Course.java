package com.group13.skillsbuildapp.model;

public class Course {
    private String name;
    private String url;
    private String description; // NEW field

    public Course(String name, String url, String description) {
        this.name = name;
        this.url = url;
        this.description = description;
    }

    // If you want to keep the old constructor, you can do an overload:
    public Course(String name, String url) {
        this(name, url, ""); // default empty description
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
