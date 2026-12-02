import java.util.Scanner;

public class Main {

    public static void displayMenu() {

        System.out.println("1. Display All Students");
        System.out.println("2. Search Student by ID");
        System.out.println("3. Update Student Grades");
        System.out.println("4. Display Student with Highest Average");
        System.out.println("5. Display Passed Students");
        System.out.println("6. Display Pass/Fail Totals");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    public static double readValidGrade(Scanner input, String subject) {

        double grade;

        do {
            System.out.print("Enter " + subject + " Grade: ");
            grade = input.nextDouble();

            if (grade < 0 || grade > 100) {
                System.out.println("Invalid grade! Please enter a grade from 0 to 100.");
            }

        } while (grade < 0 || grade > 100);

        return grade;
    }

 
    public static Student findStudentById(Student[] students, int id) {

      for (int i = 0; i < students.length; i++) {

        if (students[i] != null && students[i].getId() == id) {
            return students[i];
        }
     }

      return null;
    }
    public static void displayAllStudents(Student[] students) {

        System.out.println("\nRegistered Students: " + Student.getStudentCount());

        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }

    public static void searchStudent(Student[] students, Scanner input) {

        System.out.print("Enter Student ID: ");
        int id = input.nextInt();

        Student student = findStudentById(students, id);

        if (student != null) {
            student.displayInfo();
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void updateGrades(Student[] students, Scanner input) {

        System.out.print("Enter Student ID: ");
        int id = input.nextInt();

        Student student = findStudentById(students, id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Updating grades for: " + student.getName());

        double mathGrade = readValidGrade(input, "Math");
        double scienceGrade = readValidGrade(input, "Science");

        student.setMathGrade(mathGrade);
        student.setScienceGrade(scienceGrade);

        System.out.println("Grades updated successfully!");
    }

    public static void displayHighestAverage(Student[] students) {

        Student highestStudent = students[0];

        for (int i = 1; i < students.length; i++) {

            if (students[i].getAverage() > highestStudent.getAverage()) {
                highestStudent = students[i];
            }
        }

        System.out.println("\nStudent with the Highest Average:");
        highestStudent.displayInfo();
    }

    public static void displayPassedStudents(Student[] students) {

        boolean found = false;

        for (int i = 0; i < students.length; i++) {

            if (students[i].getAverage() >= 60) {

                students[i].displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students passed.");
        }
    }

    public static void displayPassFailTotals(Student[] students) {

        int passed = 0;
        int failed = 0;

        for (int i = 0; i < students.length; i++) {

            if (students[i].getStatus().equals("Pass")) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("Number of students passed: " + passed);
        System.out.println("Number of students failed: " + failed);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numberOfStudents;

        do {
            System.out.print("Enter number of students: ");
            numberOfStudents = input.nextInt();

            if (numberOfStudents <= 0) {
                System.out.println("Number of students must be positive!");
            }

        } while (numberOfStudents <= 0);

        Student[] students = new Student[numberOfStudents];

        for (int i = 0; i < students.length; i++) {

            System.out.println("\nEnter information for Student " + (i + 1));

            int id;

            while (true) {

                System.out.print("Enter Student ID: ");
                id = input.nextInt();

                if (findStudentById(students, id) == null) {
                    break;
                } else {
                    System.out.println("This ID already exists! Enter another ID.");
                }
            }

            input.nextLine();

            System.out.print("Enter Student Name: ");
            String name = input.nextLine();

            double mathGrade = readValidGrade(input, "Math");
            double scienceGrade = readValidGrade(input, "Science");

            students[i] = new Student(id, name, mathGrade, scienceGrade);

            System.out.println("Student added successfully!");
        }

        int choice;

        do {

            displayMenu();
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    displayAllStudents(students);
                    break;

                case 2:
                    searchStudent(students, input);
                    break;

                case 3:
                    updateGrades(students, input);
                    break;

                case 4:
                    displayHighestAverage(students);
                    break;

                case 5:
                    displayPassedStudents(students);
                    break;

                case 6:
                    displayPassFailTotals(students);
                    break;

                case 0:
                    System.out.println("Thank you for using Student Grade Manager!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
