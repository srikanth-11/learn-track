package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.exception.EmptyEntityException;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class Main {

    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            printMainMenu();

            int choice = readInt(sc);

            try {
                switch (choice) {

                    // ===== STUDENT MANAGEMENT =====
                    case 1:
                        addStudentUI(sc);
                        break;

                    case 2:
                        studentService.listStudents();
                        break;

                    case 3:
                        deactivateStudentUI(sc);
                        break;

                    // ===== COURSE MANAGEMENT =====
                    case 4:
                        addCourseUI(sc);
                        break;

                    case 5:
                        courseService.listCourses();
                        break;

                    case 6:
                        deactivateCourseUI(sc);
                        break;

                    // ===== ENROLLMENT MANAGEMENT =====
                    case 7:
                        enrollStudentUI(sc);
                        break;

                    case 8:
                        enrollmentService.listEnrollments();
                        break;

                    case 9:
                        markEnrollmentCompletedUI(sc);
                        break;

                    // ===== EXIT =====
                    case 0:
                        System.out.println("Exiting LearnTrack. Goodbye!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid menu option. Try again.");
                }

            } catch (InvalidInputException |
                     EntityNotFoundException |
                     EmptyEntityException e) {

                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    // ================= MENU =================

    private static void printMainMenu() {
        System.out.println("\n====== LearnTrack Menu ======");
        System.out.println("1  Add Student");
        System.out.println("2  View Students");
        System.out.println("3  Deactivate Student");

        System.out.println("4  Add Course");
        System.out.println("5  View Courses");
        System.out.println("6  Deactivate Course");

        System.out.println("7  Enroll Student to Course");
        System.out.println("8  View Enrollments");
        System.out.println("9  Mark Enrollment Completed");

        System.out.println("0  Exit");
        System.out.print("Choose option: ");
    }

    // ================= STUDENT UI =================

    private static void addStudentUI(Scanner sc) {
        System.out.print("First Name: ");
        String firstName = sc.next();

        System.out.print("Last Name: ");
        String lastName = sc.next();

        System.out.print("Email: ");
        String email = sc.next();

        System.out.print("Batch: ");
        String batch = sc.next();

        studentService.addStudent(firstName, lastName, email, batch);
    }

    private static void deactivateStudentUI(Scanner sc) {
        System.out.print("Enter Student ID: ");
        int id = readInt(sc);
        studentService.deactivateStudent(id);
    }

    // ================= COURSE UI =================

    private static void addCourseUI(Scanner sc) {
        System.out.print("Course Name: ");
        String name = sc.next();

        System.out.print("Course Description: ");
        String description = sc.next();

        System.out.print("Course Duration: ");
        int duration = readInt(sc);

        courseService.addCourse(name, description, duration);
    }

    private static void deactivateCourseUI(Scanner sc) {
        System.out.print("Enter Course ID: ");
        int id = readInt(sc);
        courseService.deactivateCourse(id);
    }

    // ================= ENROLLMENT UI =================

    private static void enrollStudentUI(Scanner sc) {

        System.out.println("\n--- Active Students ---");
        studentService.listActiveStudents();

        System.out.print("\nEnter Student ID: ");
        int studentId = readInt(sc);

        System.out.println("\n--- Active Courses ---");
        courseService.listActiveCourses();

        System.out.print("\nEnter Course ID: ");
        int courseId = readInt(sc);

        enrollmentService.enrollStudent(
                studentService.findStudentById(studentId),
                courseService.findCourseById(courseId)
        );
    }


    private static void markEnrollmentCompletedUI(Scanner sc) {
        System.out.print("Enter Enrollment ID: ");
        int enrollmentId = readInt(sc);
        enrollmentService.markEnrollmentCompleted(enrollmentId);
    }

    // ================= SAFE INPUT =================

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
