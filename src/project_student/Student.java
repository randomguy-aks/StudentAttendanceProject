package project_student;

public class Student {
    private String studentId;
    private String name;
    private int daysPresent;
    private int totalClasses;

    // Constructor to create a new Student object
    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.daysPresent = 0;
        this.totalClasses = 0;
    }

    // --- Defining the Methods for Attendance Management ---

    /**
     * Marks the student as present for one class.
     */
    public void markPresent() {
        this.daysPresent++;
        this.totalClasses++;
    }

    /**
     * Marks the student as absent for one class.
     */
    public void markAbsent() {
        // This will only increment total classes, not the number of days present
        this.totalClasses++;
    }

    /**
     * Calculates the attendance percentage.
     * @return The attendance percentage as a double (e.g., 75.5)
     */
    public double calculateAttendancePercentage() {
        if (totalClasses == 0) {
            return 0.0;
        }
        // Calculation: 
        return ((double) daysPresent / totalClasses) * 100;
    }

    // --- The Methods to get things ---
    
    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }
    
    public int getDaysPresent() {
        return daysPresent;
    }

    public int getTotalClasses() {
        return totalClasses;
    }

    // --- Overriding toString for easy printing of student details ---

    @Override
    public String toString() {
        return "ID: " + studentId + 
               " | Name: " + name + 
               " | Present: " + daysPresent + 
               " | Total Classes: " + totalClasses + 
               String.format(" | Percentage: %.2f%%", calculateAttendancePercentage());
    }
}