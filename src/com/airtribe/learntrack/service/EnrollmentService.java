package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EmptyEntityException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private final List<Enrollment> enrollments = new ArrayList<Enrollment>();

    public void enrollStudent(Student student, Course course) {

        InputValidator.validateEnrollment(student, course, LocalDate.now());

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                student.getId(),
                course.getId(),
                LocalDate.now().toString()
        );

        enrollments.add(enrollment);
        System.out.println("Enrollment successful");
    }

    public void listEnrollments() {
        if (enrollments.isEmpty()) {
            throw new EmptyEntityException("No enrollments available");
        }

        for (Enrollment e : enrollments) {
            System.out.println(e);
        }
    }

    public void markEnrollmentCompleted(int enrollmentId) {
        for (Enrollment e : enrollments) {
            if (e.getId() == enrollmentId) {
                e.setStatus(EnrollmentStatus.COMPLETED);
                System.out.println("Enrollment marked COMPLETED");
                return;
            }
        }
    }
}
