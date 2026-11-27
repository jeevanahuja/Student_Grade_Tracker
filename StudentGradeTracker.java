
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;

class Student {
    private String id;
    private String name;
    private ArrayList<String> courses;
    private ArrayList<Double> marks;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        courses = new ArrayList<>();
        marks = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ArrayList<String> getCourses() {
        return courses;
    }

    public ArrayList<Double> getMarks() {
        return marks;
    }

    public boolean addCourse(String course, double mark) {
        for (String existing : courses) {
            if (existing.equalsIgnoreCase(course)) {
                return false;
            }
        }

        courses.add(course);
        marks.add(mark);
        return true;
    }

    public double getAverage() {
        if (marks.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (double mark : marks) {
            total += mark;
        }

        return total / marks.size();
    }

    public double getHighest() {
        if (marks.isEmpty()) {
            return 0;
        }

        double highest = marks.get(0);

        for (double mark : marks) {
            if (mark > highest) {
                highest = mark;
            }
        }

        return highest;
    }

    public double getLowest() {
        if (marks.isEmpty()) {
            return 0;
        }

        double lowest = marks.get(0);

        for (double mark : marks) {
            if (mark < lowest) {
                lowest = mark;
            }
        }

        return lowest;
    }

    public String getRemarks() {
        if (marks.isEmpty()) {
            return "No marks available";
        }

        double average = getAverage();

        if (average >= 90) {
            return "Excellent";
        } else if (average >= 80) {
            return "Very Good";
        } else if (average >= 70) {
            return "Good";
        } else if (average >= 60) {
            return "Satisfactory";
        } else {
            return "Needs Improvement";
        }
    }

    public void displayReport() {
        System.out.println("\n----------------------------------------");
        System.out.println("STUDENT REPORT");
        System.out.println("----------------------------------------");

        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);

        if (courses.isEmpty()) {
            System.out.println("No courses added yet.");
            return;
        }

        System.out.printf("%-22s %-10s%n", "Course", "Marks");
        System.out.println("----------------------------------------");

        for (int i = 0; i < courses.size(); i++) {
            System.out.printf(
                    "%-22s %-10.2f%n",
                    courses.get(i),
                    marks.get(i)
            );
        }

        System.out.println("----------------------------------------");
        System.out.printf("Average Marks: %.2f%n", getAverage());
        System.out.printf("Highest Marks: %.2f%n", getHighest());
        System.out.printf("Lowest Marks: %.2f%n", getLowest());
        System.out.println("Remarks: " + getRemarks());
        System.out.println("----------------------------------------");
    }
}

public class StudentGradeTracker {

    private static Scanner input = new Scanner(System.in);
    private static ArrayList<Student> students = new ArrayList<>();

    private static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty. Try again.");
        }
    }

    private static int readInteger(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();

            try {
                int number = Integer.parseInt(value);

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println(
                        "Enter a number between " + min + " and " + max + "."
                );

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }

    private static double readMarks(String message) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();

            try {
                double marks = Double.parseDouble(value);

                if (Double.isFinite(marks) && marks >= 0 && marks <= 100) {
                    return marks;
                }

                System.out.println("Marks must be between 0 and 100.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid marks. Enter a valid number.");
            }
        }
    }

    private static Student findStudent(String id) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }

        return null;
    }

    private static void addStudent() {
        System.out.println("\n========== ADD STUDENT ==========");

        String id = readText("Enter student ID: ");

        if (findStudent(id) != null) {
            System.out.println("This student ID already exists.");
            return;
        }

        String name = readText("Enter student name: ");

        students.add(new Student(id, name));

        System.out.println("Student added successfully!");
    }

    private static void addCourse() {
        System.out.println("\n========== ADD COURSE ==========");

        if (students.isEmpty()) {
            System.out.println("No students available. Add a student first.");
            return;
        }

        String id = readText("Enter student ID: ");
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        String course = readText("Enter course name: ");

        for (String existing : student.getCourses()) {
            if (existing.equalsIgnoreCase(course)) {
                System.out.println("This course already exists for this student.");
                return;
            }
        }

        double marks = readMarks("Enter course marks (0-100): ");

        student.addCourse(course, marks);

        System.out.println("Course and marks added successfully!");
    }

    private static void showStudentReport() {
        System.out.println("\n========== STUDENT REPORT ==========");

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        String id = readText("Enter student ID: ");
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        student.displayReport();
    }

    private static void showAllStudents() {
        System.out.println("\n========== ALL STUDENTS ==========");

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        for (Student student : students) {
            student.displayReport();
        }

        System.out.println("\nTotal Students: " + students.size());
    }

    private static void showClassReport() {
        System.out.println("\n========== CLASS SUMMARY REPORT ==========");

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        double totalAverage = 0;
        int countedStudents = 0;

        Student highestStudent = null;
        Student lowestStudent = null;

        double highestAverage = -1;
        double lowestAverage = 101;

        double highestCourseMark = -1;
        double lowestCourseMark = 101;

        String highestCourseStudent = "";
        String lowestCourseStudent = "";
        String highestCourseName = "";
        String lowestCourseName = "";

        for (Student student : students) {

            if (student.getMarks().isEmpty()) {
                continue;
            }

            double average = student.getAverage();

            totalAverage += average;
            countedStudents++;

            if (average > highestAverage) {
                highestAverage = average;
                highestStudent = student;
            }

            if (average < lowestAverage) {
                lowestAverage = average;
                lowestStudent = student;
            }

            for (int i = 0; i < student.getMarks().size(); i++) {
                double mark = student.getMarks().get(i);

                if (mark > highestCourseMark) {
                    highestCourseMark = mark;
                    highestCourseStudent = student.getName();
                    highestCourseName = student.getCourses().get(i);
                }

                if (mark < lowestCourseMark) {
                    lowestCourseMark = mark;
                    lowestCourseStudent = student.getName();
                    lowestCourseName = student.getCourses().get(i);
                }
            }
        }

        System.out.println("Total Registered Students: " + students.size());
        System.out.println("Students With Marks: " + countedStudents);
        System.out.println("Students Without Marks: " +
                (students.size() - countedStudents));

        if (countedStudents == 0) {
            System.out.println("No marks available to calculate class statistics.");
            return;
        }

        System.out.printf(
                "Class Average: %.2f%n",
                totalAverage / countedStudents
        );

        System.out.println("\nTOP PERFORMING STUDENT");
        System.out.println("Name: " + highestStudent.getName());
        System.out.println("ID: " + highestStudent.getId());
        System.out.printf("Average: %.2f%n", highestAverage);

        System.out.println("\nLOWEST PERFORMING STUDENT");
        System.out.println("Name: " + lowestStudent.getName());
        System.out.println("ID: " + lowestStudent.getId());
        System.out.printf("Average: %.2f%n", lowestAverage);

        System.out.println("\nHIGHEST COURSE MARK");
        System.out.println("Student: " + highestCourseStudent);
        System.out.println("Course: " + highestCourseName);
        System.out.println("Marks: " + highestCourseMark);

        System.out.println("\nLOWEST COURSE MARK");
        System.out.println("Student: " + lowestCourseStudent);
        System.out.println("Course: " + lowestCourseName);
        System.out.println("Marks: " + lowestCourseMark);
    }

    private static void searchStudent() {
        System.out.println("\n========== SEARCH STUDENT ==========");

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        String id = readText("Enter student ID: ");
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Student found successfully!");
            student.displayReport();
        }
    }

    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("       SCHOOL MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add New Student");
        System.out.println("2. Add Course and Marks");
        System.out.println("3. Search Student");
        System.out.println("4. Generate Individual Student Report");
        System.out.println("5. Generate All Students Report");
        System.out.println("6. Generate Class Summary Report");
        System.out.println("7. Exit");
        System.out.println("========================================");
    }

    public static void main(String[] args) {

        try {
            while (true) {

                displayMenu();

                int choice = readInteger("Enter your choice: ", 1, 7);

                switch (choice) {
                    case 1:
                        addStudent();
                        break;

                    case 2:
                        addCourse();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        showStudentReport();
                        break;

                    case 5:
                        showAllStudents();
                        break;

                    case 6:
                        showClassReport();
                        break;

                    case 7:
                        System.out.println("Thank you for using School Management System!");
                        return;
                }
            }

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
            System.out.println("Please restart the application.");

        } finally {
            input.close();
        }
    }
}
