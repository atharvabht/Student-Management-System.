import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Console-based application to add, view, search, update and delete students. */
public class StudentManagementSystem {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final List<Student> students = new ArrayList<>();
    private static int nextId = 1;

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("====================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM    ");
        System.out.println("====================================");

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    running = false;
                    System.out.println("Thank you for using the application.");
                }
                default -> System.out.println("Invalid choice. Please select 1 to 6.");
            }
        }
        INPUT.close();
    }

    private static void printMenu() {
        System.out.println("\n------------- MENU -------------");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student details");
        System.out.println("5. Delete student");
        System.out.println("6. Exit");
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        String name = readNonEmpty("Student name: ");
        String course = readNonEmpty("Course: ");
        double marks = readMarks("Marks (0-100): ");
        Student student = new Student(nextId++, name, course, marks);
        students.add(student);
        System.out.println("Student added successfully. Assigned ID: " + student.getId());
    }

    private static void viewStudents() {
        System.out.println("\n--- Student Records ---");
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        printTableHeader();
        for (Student student : students) System.out.println(student);
    }

    private static void searchStudent() {
        int id = readInt("Enter student ID to search: ");
        Student student = findById(id);
        if (student == null) {
            System.out.println("No student found with ID " + id + ".");
        } else {
            printTableHeader();
            System.out.println(student);
        }
    }

    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        Student student = findById(id);
        if (student == null) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }
        System.out.println("Leave a field blank to keep its current value.");
        System.out.print("New name (" + student.getName() + "): ");
        String name = INPUT.nextLine().trim();
        if (!name.isEmpty()) student.setName(name);

        System.out.print("New course (" + student.getCourse() + "): ");
        String course = INPUT.nextLine().trim();
        if (!course.isEmpty()) student.setCourse(course);

        while (true) {
            System.out.print("New marks (" + student.getMarks() + ", blank to keep): ");
            String value = INPUT.nextLine().trim();
            if (value.isEmpty()) break;
            try {
                double marks = Double.parseDouble(value);
                if (marks < 0 || marks > 100) {
                    System.out.println("Marks must be between 0 and 100.");
                    continue;
                }
                student.setMarks(marks);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
        System.out.println("Student details updated successfully.");
    }

    private static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");
        Student student = findById(id);
        if (student == null) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }
        students.remove(student);
        System.out.println("Student record deleted successfully.");
    }

    private static Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) return student;
        }
        return null;
    }

    private static void printTableHeader() {
        System.out.printf("%-6s %-22s %-18s %-8s %-5s%n", "ID", "NAME", "COURSE", "MARKS", "GRADE");
        System.out.println("---------------------------------------------------------------");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static double readMarks(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double marks = Double.parseDouble(INPUT.nextLine().trim());
                if (marks >= 0 && marks <= 100) return marks;
                System.out.println("Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
