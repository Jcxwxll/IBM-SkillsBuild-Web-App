package com.group13.skillsbuildapp.dto;

public class GlobalLeaderboard {
    private Long id;           // newly added
    private String name;
    private long completionCount;

    // Constructor for global leaderboard (when we only pass name, count)
    public GlobalLeaderboard(String name, long completionCount) {
        this.name = name;
        this.completionCount = completionCount;
    }

    // NEW Constructor for friend leaderboard that includes user ID
    public GlobalLeaderboard(Long id, String name, long completionCount) {
        this.id = id;
        this.name = name;
        this.completionCount = completionCount;
    }

    // Getters and setters...
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public long getCompletionCount() {
        return completionCount;
    }
    public void setCompletionCount(long completionCount) {
        this.completionCount = completionCount;
    }
}
