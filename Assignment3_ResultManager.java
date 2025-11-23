// ResultManager.java
import java.util.Scanner;

public class ResultManager {
    private Student[] students;
    private int studentCount;
    private Scanner scanner;

    public ResultManager(int maxStudents) {
        students = new Student[maxStudents];
        studentCount = 0;
        scanner = new Scanner(System.in);
    }

    // Add student
    public void addStudent() {
        try {
            System.out.print("Enter Roll Number: ");
            int rollNumber = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            System.out.print("Enter Student Name: ");
            String studentName = scanner.nextLine();

            int[] marks = new int[3];
            for (int i = 0; i < 3; i++) {
                System.out.print("Enter marks for subject " + (i + 1) + ": ");
                marks[i] = scanner.nextInt();
            }

            Student student = new Student(rollNumber, studentName, marks);
            students[studentCount++] = student;
            System.out.println("Student added successfully.");

        } catch (InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: Invalid input.");
            scanner.nextLine(); // Clear buffer
        } finally {
            System.out.println("Returning to main menu...");
        }
    }

    // Show student details
    public void showStudentDetails() {
        try {
            System.out.print("Enter Roll Number to search: ");
            int rollNumber = scanner.nextInt();

            boolean found = false;
            for (int i = 0; i < studentCount; i++) {
                if (students[i].getRollNumber() == rollNumber) {
                    students[i].displayResult();
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Student not found.");
            }

        } catch (Exception e) {
            System.out.println("Error: Invalid input.");
            scanner.nextLine(); // Clear buffer
        } finally {
            System.out.println("Search completed.");
        }
    }

    // Main menu
    public void mainMenu() {
        int choice = 0;

        do {
            System.out.println("\n===== Student Result Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Show Student Details");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        showStudentDetails();
                        break;
                    case 3:
                        System.out.println("Exiting program. Thank you!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 1-3.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear buffer
                choice = 0;
            }
        } while (choice != 3);

        scanner.close();
    }

    public static void main(String[] args) {
        ResultManager manager = new ResultManager(50);
        manager.mainMenu();
    }
}