package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.*;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    public void addCourse(String courseName, String description, int duration) {

        InputValidator.validateCourse(courseName, description);

        Course course = new Course(
                IdGenerator.getNextCourseId(),
                courseName,
                description,
                duration
        );

        courses.add(course);
        System.out.println("Course added successfully.");
    }

    public Course findCourseById(int id) {
        for (Course c : courses) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course not found");
    }

    public void listCourses() {
        if (courses.isEmpty()) {
            throw new EmptyEntityException("No courses available");
        }

        for (Course c : courses) {
            System.out.println(
                    c.getId() + " - " +
                            c.getCourseName() +
                            " | Active: " + c.isActive()
            );
        }
    }

    public void deactivateCourse(int id) {
        Course course = findCourseById(id);
        course.deactivate();
        System.out.println("Course deactivated");
    }

    public void listActiveCourses() {
        if (courses.isEmpty()) {
            throw new EmptyEntityException("No courses available");
        }

        for (Course c : courses) {
            if (c.isActive()) {
                System.out.println(
                        c.getId() + " - " + c.getCourseName()
                );
            }
        }
    }

}
