package com.course.model;

import java.math.BigDecimal;

public class Course {
    private int courseId;
    private String courseTitle;
    private String description;
    private int instructorId;
    private int categoryId;
    private BigDecimal price;
    private int durationHours;
    private String level;
    private String status;
    
    public Course() {}
    
    public Course(String courseTitle, String description, int instructorId, int categoryId,
                  BigDecimal price, int durationHours, String level) {
        this.courseTitle = courseTitle;
        this.description = description;
        this.instructorId = instructorId;
        this.categoryId = categoryId;
        this.price = price;
        this.durationHours = durationHours;
        this.level = level;
        this.status = "Draft";
    }
    
    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    
    public String getCourseTitle() { return courseTitle; }
    public void setCourseTitle(String courseTitle) { this.courseTitle = courseTitle; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public int getInstructorId() { return instructorId; }
    public void setInstructorId(int instructorId) { this.instructorId = instructorId; }
    
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    
    public int getDurationHours() { return durationHours; }
    public void setDurationHours(int durationHours) { this.durationHours = durationHours; }
    
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return courseTitle + " (" + level + ") - $" + price;
    }
}