import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("Thank you for using Student Management System!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Check if ID already exists
        if (findStudentById(id) != null) {
            System.out.println("Student with ID " + id + " already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        students.add(new Student(id, name, age, course, marks));
        System.out.println("Student added successfully!");
    }

    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\n------------------- STUDENT LIST -------------------");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("----------------------------------------------------");
        System.out.println("Total Students: " + students.size());
    }

    private static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = findStudentById(id);
        if (s != null) {
            System.out.println("\nStudent Found:");
            System.out.println(s);
        } else {
            System.out.println("Student with ID " + id + " not found!");
        }
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = findStudentById(id);
        if (s == null) {
            System.out.println("Student with ID " + id + " not found!");
            return;
        }

        System.out.println("Current Details: " + s);
        System.out.println("\nEnter new details (leave blank to keep current value):");

        System.out.print("New Name [" + s.getName() + "]: ");
        String name = sc.nextLine();
        if (!name.isEmpty()) s.setName(name);

        System.out.print("New Age [" + s.getAge() + "]: ");
        String ageStr = sc.nextLine();
        if (!ageStr.isEmpty()) s.setAge(Integer.parseInt(ageStr));

        System.out.print("New Course [" + s.getCourse() + "]: ");
        String course = sc.nextLine();
        if (!course.isEmpty()) s.setCourse(course);

        System.out.print("New Marks [" + s.getMarks() + "]: ");
        String marksStr = sc.nextLine();
        if (!marksStr.isEmpty()) s.setMarks(Double.parseDouble(marksStr));

        System.out.println("Student updated successfully!");
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = findStudentById(id);
        if (s == null) {
            System.out.println("Student with ID " + id + " not found!");
            return;
        }

        students.remove(s);
        System.out.println("Student deleted successfully!");
    }

    private static Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }
}