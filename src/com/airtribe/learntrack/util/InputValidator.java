package com.airtribe.learntrack.util;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.InvalidInputException;

import java.time.LocalDate;

public class InputValidator {

    public static void validateStudent(
            String firstName,
            String lastName,
            String email
    ) {
        if (firstName == null || lastName == null || email == null) {
            throw new InvalidInputException("Student fields cannot be null");
        }

        if (firstName.length() > 30 || lastName.length() > 30) {
            throw new InvalidInputException("Name length exceeded");
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new InvalidInputException("Invalid email format");
        }
    }

    public static void validateCourse(
            String courseName,
            String description
    ) {
        if (courseName.length() > 30) {
            throw new InvalidInputException("Course name too long");
        }

        if (description.length() > 200) {
            throw new InvalidInputException("Description too long");
        }
    }

    public static void validateEnrollment(
            Student student,
            Course course,
            LocalDate date
    ) {
        if (!student.isActive()) {
            throw new InvalidInputException("Student is inactive");
        }

        if (!course.isActive()) {
            throw new InvalidInputException("Course is inactive");
        }

        if (date.isAfter(LocalDate.now())) {
            throw new InvalidInputException("Enrollment date cannot be future");
        }
    }
}
