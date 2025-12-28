package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.EnrollmentStatus;

public class Enrollment {

    private final int id;
    private final int studentId;
    private final int courseId;
    private String enrollmentDate;
    private EnrollmentStatus status;

    public Enrollment(int id, int studentId, int courseId, String date) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = date;
        this.status = EnrollmentStatus.ACTIVE;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

    public int getId(){
        return id;
    }

    public String toString() {
        return "Enrollment[id=" + id +
                ", studentId=" + studentId +
                ", courseId=" + courseId +
                ", status=" + status + "]";
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }
}
