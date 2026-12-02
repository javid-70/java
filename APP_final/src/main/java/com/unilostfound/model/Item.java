package com.unilostfound.model;

import java.time.LocalDateTime;

public class Item {
    private long id;
    private String title;
    private String description;
    private String category;
    private String location;
    private String imagePath;
    private Status status; // LOST, FOUND, CLAIMED
    private long reporterUserId;
    private LocalDateTime reportedAt;

    public enum Status { LOST, FOUND, CLAIMED }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public long getReporterUserId() { return reporterUserId; }
    public void setReporterUserId(long reporterUserId) { this.reporterUserId = reporterUserId; }
    public LocalDateTime getReportedAt() { return reportedAt; }
    public void setReportedAt(LocalDateTime reportedAt) { this.reportedAt = reportedAt; }
}



