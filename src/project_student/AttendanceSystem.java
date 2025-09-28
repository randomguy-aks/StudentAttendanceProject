package project_student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AttendanceSystem {
    
    // A list to store all Student objects (in-memory database)
    private List<Student> studentList;
    private Scanner scanner;

    public AttendanceSystem() {
        studentList = new ArrayList<>();
        scanner = new Scanner(System.in);
        // Add a few dummy students to start with
        studentList.add(new Student("24BEY10140", "Akshat Aditya"));
        studentList.add(new Student("24BEY10154", "Devansh Mishra"));
        
    }

    // --- Core System Methods ---

    /**
     * Finds a student by their ID.
     * @param id The Student ID to search for.
     * @return The Student object if found, otherwise null.
     */
    private Student findStudent(String id) {
        for (Student student : studentList) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }

    /**
     * Adds a new student to the system.
     */
    public void addStudent() {
        System.out.print("Enter new Student ID (e.g., S004): ");
        String id = scanner.next().trim();
        scanner.nextLine(); // Consume newline
        
        if (findStudent(id) != null) {
            System.out.println(" Error: Student with ID " + id + " already exists.");
            return;
        }
        
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();
        
        Student newStudent = new Student(id, name);
        studentList.add(newStudent);
        System.out.println(" Success: Student " + name + " added.");
    }
    
    /**
     * Marks a student present or absent.
     * @param isPresent true for Present, false for Absent.
     */
    public void recordAttendance(boolean isPresent) {
        System.out.print("Enter Student ID to mark " + (isPresent ? "PRESENT" : "ABSENT") + ": ");
        String id = scanner.next().trim();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println(" Error: Student with ID " + id + " not found.");
            return;
        }

        if (isPresent) {
            student.markPresent();
            System.out.println(" Success: " + student.getName() + " marked PRESENT.");
        } else {
            student.markAbsent();
            System.out.println(" Success: " + student.getName() + " marked ABSENT.");
        }
    }

    /**
     * Displays the attendance record for a single student.
     */
    public void viewStudentAttendance() {
        System.out.print("Enter Student ID to view record: ");
        String id = scanner.next().trim();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println(" Error: Student with ID " + id + " not found.");
            return;
        }

        System.out.println("\n--- Attendance Record for " + student.getName() + " ---");
        System.out.println(student);
        System.out.println("----------------------------------------------\n");
    }

    /**
     * Displays the full attendance list for all students.
     */
    public void viewAllAttendance() {
        if (studentList.isEmpty()) {
            System.out.println(" No students in the system.");
            return;
        }

        System.out.println("\n============== FULL ATTENDANCE REPORT ==============");
        for (Student student : studentList) {
            System.out.println(student);
        }
        System.out.println("====================================================\n");
    }

    // --- Main Menu and Execution ---

    public void displayMenu() {
        System.out.println("\n--- Student Attendance Record System ---");
        System.out.println("1. Add New Student");
        System.out.println("2. Mark Present (Today)");
        System.out.println("3. Mark Absent (Today)");
        System.out.println("4. View Single Student Attendance");
        System.out.println("5. View All Student Attendance");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    public void run() {
        int choice;
        do {
            displayMenu();
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        recordAttendance(true);
                        break;
                    case 3:
                        recordAttendance(false);
                        break;
                    case 4:
                        viewStudentAttendance();
                        break;
                    case 5:
                        viewAllAttendance();
                        break;
                    case 6:
                        System.out.println(" Exiting System. Goodbye!");
                        break;
                    default:
                        System.out.println(" Invalid choice. Please try again.");
                }
            } else {
                System.out.println("⚠ Invalid input. Please enter a number.");
                scanner.next(); // Consume the invalid input
                choice = 0; // Keep the loop running
            }
        } while (choice != 6);
        scanner.close(); // Close the scanner when done
    }

    public static void main(String[] args) {
        AttendanceSystem system = new AttendanceSystem();
        system.run();
    }
}