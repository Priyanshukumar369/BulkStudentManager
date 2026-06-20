package studentmanager;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main.java
 * Entry point of the Bulk Student Record Manager.
 * Provides a console-based menu for all CRUD operations.
 */
public class Main {

    static Scanner scanner = new Scanner(System.in);
    static StudentDAO dao  = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║    BULK STUDENT RECORD MANAGER           ║");
        System.out.println("║    Java JDBC + MySQL Project             ║");
        System.out.println("╚══════════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1  -> addStudent();
                case 2  -> viewAllStudents();
                case 3  -> searchStudent();
                case 4  -> updateStudent();
                case 5  -> deleteStudent();
                case 6  -> bulkAddStudents();
                case 0  -> { running = false; System.out.println("\nGoodbye!"); }
                default -> System.out.println("\n  Invalid choice. Please try again.\n");
            }
        }
        scanner.close();
    }

    // ─────────────────────────────────────────────────────────────────────────
    // MENU
    // ─────────────────────────────────────────────────────────────────────────
    static void printMenu() {
        System.out.println("\n┌─────────────────────────────────┐");
        System.out.println("│           MAIN MENU              │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│  1. Add Student                  │");
        System.out.println("│  2. View All Students            │");
        System.out.println("│  3. Search Student by ID         │");
        System.out.println("│  4. Update Student               │");
        System.out.println("│  5. Delete Student               │");
        System.out.println("│  6. Bulk Add Students            │");
        System.out.println("│  0. Exit                         │");
        System.out.println("└─────────────────────────────────┘");
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 1. ADD STUDENT
    // ─────────────────────────────────────────────────────────────────────────
    static void addStudent() {
        System.out.println("\n── Add New Student ──────────────────");
        String name   = readString("Enter Name   : ");
        String email  = readString("Enter Email  : ");
        String course = readString("Enter Course : ");

        Student s = new Student(name, email, course);
        boolean success = dao.addStudent(s);

        if (success)
            System.out.println("  ✓ Student added successfully!");
        else
            System.out.println("  ✗ Failed to add student.");
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 2. VIEW ALL STUDENTS
    // ─────────────────────────────────────────────────────────────────────────
    static void viewAllStudents() {
        System.out.println("\n── All Students ─────────────────────");
        List<Student> students = dao.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("  No students found in the database.");
            return;
        }

        System.out.println("+------+----------------------+---------------------------+------------+");
        System.out.println("| ID   | Name                 | Email                     | Course     |");
        System.out.println("+------+----------------------+---------------------------+------------+");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("+------+----------------------+---------------------------+------------+");
        System.out.println("  Total records: " + students.size());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 3. SEARCH STUDENT
    // ─────────────────────────────────────────────────────────────────────────
    static void searchStudent() {
        System.out.println("\n── Search Student ───────────────────");
        int id = readInt("Enter Student ID: ");

        Student s = dao.getStudentById(id);
        if (s != null) {
            System.out.println("+------+----------------------+---------------------------+------------+");
            System.out.println("| ID   | Name                 | Email                     | Course     |");
            System.out.println("+------+----------------------+---------------------------+------------+");
            System.out.println(s);
            System.out.println("+------+----------------------+---------------------------+------------+");
        } else {
            System.out.println("  No student found with ID: " + id);
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 4. UPDATE STUDENT
    // ─────────────────────────────────────────────────────────────────────────
    static void updateStudent() {
        System.out.println("\n── Update Student ───────────────────");
        int id = readInt("Enter Student ID to update: ");

        Student existing = dao.getStudentById(id);
        if (existing == null) {
            System.out.println("  No student found with ID: " + id);
            return;
        }

        System.out.println("  Current record: " + existing);
        System.out.println("  (Enter new values below)");

        String name   = readString("New Name   [" + existing.getName()   + "]: ");
        String email  = readString("New Email  [" + existing.getEmail()  + "]: ");
        String course = readString("New Course [" + existing.getCourse() + "]: ");

        // Keep old value if user just presses Enter
        if (name.isEmpty())   name   = existing.getName();
        if (email.isEmpty())  email  = existing.getEmail();
        if (course.isEmpty()) course = existing.getCourse();

        boolean success = dao.updateStudent(id, name, email, course);
        if (success)
            System.out.println("  ✓ Student updated successfully!");
        else
            System.out.println("  ✗ Failed to update student.");
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 5. DELETE STUDENT
    // ─────────────────────────────────────────────────────────────────────────
    static void deleteStudent() {
        System.out.println("\n── Delete Student ───────────────────");
        int id = readInt("Enter Student ID to delete: ");

        Student existing = dao.getStudentById(id);
        if (existing == null) {
            System.out.println("  No student found with ID: " + id);
            return;
        }

        System.out.println("  Record to delete: " + existing);
        String confirm = readString("  Are you sure? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes")) {
            boolean success = dao.deleteStudent(id);
            if (success)
                System.out.println("  ✓ Student deleted successfully!");
            else
                System.out.println("  ✗ Failed to delete student.");
        } else {
            System.out.println("  Delete cancelled.");
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 6. BULK ADD STUDENTS
    // ─────────────────────────────────────────────────────────────────────────
    static void bulkAddStudents() {
        System.out.println("\n── Bulk Add Students ────────────────");
        int count = readInt("How many students to add? ");

        List<Student> students = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            System.out.println("\n  Student " + i + " of " + count + ":");
            String name   = readString("  Name   : ");
            String email  = readString("  Email  : ");
            String course = readString("  Course : ");
            students.add(new Student(name, email, course));
        }

        System.out.println("\n  Inserting " + count + " records using batch...");
        int inserted = dao.bulkAddStudents(students);
        System.out.println("  ✓ Successfully inserted " + inserted + " out of " + count + " records.");
    }

    // ─────────────────────────────────────────────────────────────────────────
    // HELPER METHODS
    // ─────────────────────────────────────────────────────────────────────────
    static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.");
            }
        }
    }
}
