import java.util.*;

class Student {
    private String name;
    private int age;
    private double grade;
    private String studentId;
    private String contact;

    public Student(String name, int age, double grade, String studentId, String contact) {
        this.name = name;
        // setAge(age);
        // setGrade(grade);
        this.studentId = studentId;
        this.contact = contact;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGrade() { return grade; }
    public String getStudentId() { return studentId; }
    public String getContact() { return contact; }

    // Setters with validation
    public void setName(String name) { this.name = name; }

    public void setAge(int age) {
        if (age > 0) this.age = age;
        else System.out.println("❌ Age must be positive!");
    }

    public void setGrade(double grade) {
        if (grade >= 0 && grade <= 100) this.grade = grade;
        else System.out.println("❌ Grade must be between 0 and 100!");
    }

    public void setContact(String contact) { this.contact = contact; }

    public void displayInfo() {
        System.out.println("\nStudent ID: " + studentId);
        System.out.println("Name      : " + name);
        System.out.println("Age       : " + age);
        System.out.println("Grade     : " + grade);
        System.out.println("Contact   : " + contact);
        System.out.println("-".repeat(30));
    }
}

public class StudentInformationSystem {

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            System.out.println("\n=== STUDENT INFORMATION SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudent1();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 6 -> {
                        running = false;
                        System.out.println("👋 Exiting...");
                    }
                    default -> System.out.println("❌ Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("❌ Please enter a valid number!");
            }
        }
    }

    // ================= ADD =================
    private static void addStudent() {
        System.out.println("\n=== ADD STUDENT ===");

        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        int age = readInt("Age: ");
        double grade = readDouble("Grade: ");

        System.out.print("Contact: ");
        String contact = scanner.nextLine();

        students.add(new Student(name, age, grade, id, contact));
        System.out.println("✅ Student added!");
    }

    // ================= VIEW =================
    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("❌ No students found!");
            return;
        }

        System.out.printf("\n%-10s %-20s %-5s %-7s %-15s\n",
                "ID", "Name", "Age", "Grade", "Contact");
        System.out.println("-".repeat(60));

        for (Student s : students) {
            System.out.printf("%-10s %-20s %-5d %-7.2f %-15s\n",
                    s.getStudentId(), s.getName(),
                    s.getAge(), s.getGrade(), s.getContact());
        }
    }

    // ================= SEARCH =================
    private static void searchStudent1() {
        System.out.print("\nEnter ID or Name: ");
        String input = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(input) ||
                s.getName().toLowerCase().contains(input)) {

                s.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("❌ Student not found!");
        }
    }

    // ================= UPDATE =================
    private static void updateStudent() {
        System.out.print("\nEnter Student ID to update: ");
        String id = scanner.nextLine();

        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {

                System.out.print("New Name: ");
                s.setName(scanner.nextLine());

                s.setAge(readInt("New Age: "));
                s.setGrade(readDouble("New Grade: "));

                System.out.print("New Contact: ");
                s.setContact(scanner.nextLine());

                System.out.println("✅ Updated successfully!");
                return;
            }
        }

        System.out.println("❌ Student not found!");
    }

    // ================= DELETE =================
    private static void deleteStudent() {
        System.out.print("\nEnter Student ID to delete: ");
        String id = scanner.nextLine();

        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getStudentId().equalsIgnoreCase(id)) {
                iterator.remove();
                System.out.println("✅ Student deleted!");
                return;
            }
        }

        System.out.println("❌ Student not found!");
    }

    // ================= SAFE INPUT =================
    private static int readInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Invalid number!");
            }
        }
    }

    private static double readDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Invalid number!");
            }
        }
    }
}
