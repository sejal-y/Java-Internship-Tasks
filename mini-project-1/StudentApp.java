
import java.util.*;
import java.nio.file.*;
import java.io.IOException;

class Student {

    int id;
    String name;
    double gpa;

    Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", GPA: " + gpa;
    }
}

public class StudentApp {

    static ArrayList<Student> students = new ArrayList<>();

    static String fileName = "students.txt";

    // Load students from file
    static void loadStudents() {

        try {

            Path path = Path.of(fileName);

            if (Files.exists(path)) {

                List<String> lines = Files.readAllLines(path);

                for (String line : lines) {

                    String[] data = line.split(",");

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    double gpa = Double.parseDouble(data[2]);

                    students.add(new Student(id, name, gpa));
                }
            }

        }
        catch (IOException | NumberFormatException e) {
            System.out.println("Error loading student records.");
        }
    }

    // Save students to file
    static void saveStudents() {

        try {

            StringBuilder data = new StringBuilder();

            for (Student s : students) {
                data.append(s.id).append(",")
                    .append(s.name).append(",")
                    .append(s.gpa).append("\n");
            }

            Files.writeString(Path.of(fileName), data.toString());

        }
        catch (IOException e) {
            System.out.println("Error saving student records.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        loadStudents();

        while (true) {

            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    boolean exists = false;

                    for (Student s : students) {
                        if (s.id == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("ID already exists!");
                        break;
                    }

                    System.out.print("Enter Name (one word): ");
                    String name = sc.next();

                    System.out.print("Enter GPA: ");
                    double gpa = sc.nextDouble();

                    if (gpa < 0 || gpa > 10) {
                        System.out.println("Invalid GPA!");
                        break;
                    }

                    students.add(new Student(id, name, gpa));
                    saveStudents();

                    System.out.println("Student added successfully!");
                    break;

                case 2:

                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:

                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.id == searchId) {
                            System.out.println(s);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:

                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();

                    boolean removed = students.removeIf(
                        s -> s.id == removeId
                    );

                    if (removed) {
                        saveStudents();
                        System.out.println("Student removed!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5:

                    saveStudents();
                    System.out.println("Data saved. Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
