package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.*;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public void addStudent(String firstName, String lastName, String email, String batch) {

        InputValidator.validateStudent(firstName, lastName, email);

        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName,
                lastName,
                email,
                batch
        );

        students.add(student);
        System.out.println("Student added successfully.");
    }

    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new EntityNotFoundException("Student not found");
    }

    public void listStudents() {
        if (students.isEmpty()) {
            throw new EmptyEntityException("No students available");
        }

        for (Student s : students) {
            System.out.println(
                    s.getId() + " - " +
                            s.getDisplayName() +
                            " | Active: " + s.isActive()
            );
        }
    }

    public void deactivateStudent(int id) {
        Student student = findStudentById(id);
        student.deactivate();
        System.out.println("Student deactivated");
    }

    public void listActiveStudents() {
        if (students.isEmpty()) {
            throw new EmptyEntityException("No students available");
        }

        for (Student s : students) {
            if (s.isActive()) {
                System.out.println(
                        s.getId() + " - " + s.getDisplayName()
                );
            }
        }
    }

}
