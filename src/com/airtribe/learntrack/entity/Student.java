package com.airtribe.learntrack.entity;

public class Student extends Person {

    private final String batch;
    private boolean active;

    public Student(int id, String firstName, String lastName, String email, String batch ){
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        active = false;
    }

    @Override
    public String getDisplayName() {
        return "Student: " + super.getDisplayName();
    }

}
