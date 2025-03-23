package com.group13.skillsbuildapp.dto;


// this class transfers the usernames and course completion count on the global leaderboard
public class GlobalLeaderboard {
    private String name;
    private long courseCount;

    public GlobalLeaderboard(String name, long courseCount) {
        this.name = name;
        this.courseCount = courseCount;
    }

    // getters and setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public long getCourseCount() {
        return courseCount;
    }
    public void setCourseCount(long courseCount) {
        this.courseCount = courseCount;
    }
}