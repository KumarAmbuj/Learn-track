package com.airtribe.learntrack;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.constants.MenuOptions;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to LearnTrack ===");

        boolean running = true;
        while (running) {
            try {
                displayMainMenu();
                int choice = getIntInput();

                switch (choice) {
                    case MenuOptions.STUDENT_MANAGEMENT:
                        handleStudentMenu();
                        break;
                    case MenuOptions.COURSE_MANAGEMENT:
                        handleCourseMenu();
                        break;
                    case MenuOptions.ENROLLMENT_MANAGEMENT:
                        handleEnrollmentMenu();
                        break;
                    case MenuOptions.EXIT:
                        running = false;
                        System.out.println("Thank you for using LearnTrack!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void handleStudentMenu() {
        boolean back = false;
        while (!back) {
            try {
                displayStudentMenu();
                int choice = getIntInput();

                switch (choice) {
                    case MenuOptions.ADD_STUDENT:
                        addStudent();
                        break;
                    case MenuOptions.VIEW_ALL_STUDENTS:
                        viewAllStudents();
                        break;
                    case MenuOptions.SEARCH_STUDENT:
                        searchStudent();
                        break;
                    case MenuOptions.DEACTIVATE_STUDENT:
                        deactivateStudent();
                        break;
                    case MenuOptions.BACK:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void displayStudentMenu() {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate Student");
        System.out.println("5. Back to Main Menu");
        System.out.print("Enter your choice: ");
    }

    private static void addStudent() throws InvalidInputException {
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter email (optional, press Enter to skip): ");
        String email = scanner.nextLine();
        if (email.trim().isEmpty()) {
            email = null;
        }

        System.out.print("Enter batch: ");
        String batch = scanner.nextLine();

        studentService.addStudent(firstName, lastName, email, batch);
    }

    private static void viewAllStudents() {
        ArrayList<Student> students = studentService.listAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("\n--- All Students ---");
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    private static void searchStudent() {
        try {
            System.out.print("Enter student ID: ");
            int id = getIntInput();
            Student student = studentService.findStudentById(id);
            System.out.println("\n" + student);
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        try {
            System.out.print("Enter student ID to deactivate: ");
            int id = getIntInput();
            studentService.deactivateStudent(id);
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleCourseMenu() {
        boolean back = false;
        while (!back) {
            try {
                displayCourseMenu();
                int choice = getIntInput();

                switch (choice) {
                    case MenuOptions.ADD_COURSE:
                        addCourse();
                        break;
                    case MenuOptions.VIEW_ALL_COURSES:
                        viewAllCourses();
                        break;
                    case MenuOptions.TOGGLE_COURSE_STATUS:
                        toggleCourseStatus();
                        break;
                    case 4:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void displayCourseMenu() {
        System.out.println("\n--- Course Management ---");
        System.out.println("1. Add New Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Toggle Course Status");
        System.out.println("4. Back to Main Menu");
        System.out.print("Enter your choice: ");
    }

    private static void addCourse() throws InvalidInputException {
        System.out.print("Enter course name: ");
        String courseName = scanner.nextLine();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.print("Enter duration in weeks: ");
        int duration = getIntInput();

        courseService.addCourse(courseName, description, duration);
    }

    private static void viewAllCourses() {
        ArrayList<Course> courses = courseService.listAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            System.out.println("\n--- All Courses ---");
            for (Course course : courses) {
                System.out.println(course);
            }
        }
    }

    private static void toggleCourseStatus() {
        try {
            System.out.print("Enter course ID: ");
            int id = getIntInput();
            courseService.toggleCourseStatus(id);
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleEnrollmentMenu() {
        boolean back = false;
        while (!back) {
            try {
                displayEnrollmentMenu();
                int choice = getIntInput();

                switch (choice) {
                    case MenuOptions.ENROLL_STUDENT:
                        enrollStudent();
                        break;
                    case MenuOptions.VIEW_STUDENT_ENROLLMENTS:
                        viewStudentEnrollments();
                        break;
                    case MenuOptions.UPDATE_ENROLLMENT_STATUS:
                        updateEnrollmentStatus();
                        break;
                    case 4:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void displayEnrollmentMenu() {
        System.out.println("\n--- Enrollment Management ---");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. View Student Enrollments");
        System.out.println("3. Update Enrollment Status");
        System.out.println("4. Back to Main Menu");
        System.out.print("Enter your choice: ");
    }

    private static void enrollStudent() {
        try {
            System.out.print("Enter student ID: ");
            int studentId = getIntInput();

            System.out.print("Enter course ID: ");
            int courseId = getIntInput();

            enrollmentService.enrollStudent(studentId, courseId);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewStudentEnrollments() {
        try {
            System.out.print("Enter student ID: ");
            int studentId = getIntInput();

            ArrayList<Enrollment> enrollments = enrollmentService.getStudentEnrollments(studentId);
            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this student.");
            } else {
                System.out.println("\n--- Student Enrollments ---");
                for (Enrollment enrollment : enrollments) {
                    System.out.println(enrollment);
                }
            }
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateEnrollmentStatus() {
        try {
            System.out.print("Enter enrollment ID: ");
            int enrollmentId = getIntInput();

            System.out.println("Select status:");
            System.out.println("1. ACTIVE");
            System.out.println("2. COMPLETED");
            System.out.println("3. CANCELLED");
            System.out.print("Enter choice: ");
            int statusChoice = getIntInput();

            EnrollmentStatus status;
            switch (statusChoice) {
                case 1:
                    status = EnrollmentStatus.ACTIVE;
                    break;
                case 2:
                    status = EnrollmentStatus.COMPLETED;
                    break;
                case 3:
                    status = EnrollmentStatus.CANCELLED;
                    break;
                default:
                    System.out.println("Invalid status choice.");
                    return;
            }

            enrollmentService.updateEnrollmentStatus(enrollmentId, status);
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}
