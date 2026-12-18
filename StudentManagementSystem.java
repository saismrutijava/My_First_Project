import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readMarks(String message) {
        while (true) {
            System.out.print(message);
            try {
                double marks = Double.parseDouble(sc.nextLine().trim());
                if (marks >= 0 && marks <= 100) {
                    return marks;
                }
                System.out.println("Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numeric marks.");
            }
        }
    }

    private static Student findStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    private static void addStudent() {
        int id = readInt("Enter Student ID: ");

        if (findStudent(id) != null) {
            System.out.println("That student ID already exists.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        double marks = readMarks("Enter Marks (0-100): ");
        students.add(new Student(id, name, marks));
        System.out.println("Student added successfully!");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n--- All Student Records ---");
        for (Student student : students) {
            student.display();
        }
    }

    private static void searchStudent() {
        int id = readInt("Enter Student ID to search: ");
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Student found:");
            student.display();
        }
    }

    private static void updateStudent() {
        int id = readInt("Enter Student ID to update: ");
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty. Update cancelled.");
            return;
        }

        double marks = readMarks("Enter New Marks (0-100): ");
        student.setName(name);
        student.setMarks(marks);
        System.out.println("Student updated successfully!");
    }

    private static void deleteStudent() {
        int id = readInt("Enter Student ID to delete: ");
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        }
    }

    private static void showMenu() {
        System.out.println("\n================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("================================");
    }

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("Welcome to Student Management System!");

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose 1 to 6.");
            }
        }

        sc.close();
    }
}
