package com.airtribe.learntrack.entity;

public class Course {
    private final int id;
    private final String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;

    public Course(int id, String name, String description, int duration) {
        this.id = id;
        this.courseName = name;
        this.description = description;
        this.durationInWeeks = duration;
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        this.active = false;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }
}
