
import java.util.*;

class Student implements Comparable<Student> {

    int id;
    String name;
    double gpa;

    Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    // Sort by GPA using Comparable
    public int compareTo(Student s) {
        return Double.compare(s.gpa, this.gpa);
    }

    public String toString() {
        return id + " - " + name + " - GPA: " + gpa;
    }
}

public class StudentDirectory {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display Students");
            System.out.println("5. Sort by GPA");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter GPA: ");
                    double gpa = sc.nextDouble();

                    students.add(new Student(id, name, gpa));
                    System.out.println("Student added!");
                    break;

                case 2:
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();

                    boolean removed = students.removeIf(s -> s.id == removeId);

                    if (removed)
                        System.out.println("Student removed!");
                    else
                        System.out.println("Student not found!");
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

                    if (!found)
                        System.out.println("Student not found!");
                    break;

                case 4:
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 5:
                    Collections.sort(students);
                    System.out.println("Students sorted by GPA!");
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
