
import java.util.Scanner;

class Student {
    int id;
    String name;
    int age;
    String department;
    double marks;

    Student(int id, String name, int age, String department, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age +
                ", Dept: " + department + ", Marks: " + marks);
    }
}

public class StudentRecordSystem {

    static Student[] students = new Student[100];
    static int count = 0;

    public static void addStudent(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students[count] = new Student(id, name, age, dept, marks);
        count++;

        System.out.println("Student added successfully!");
    }

    public static void displayAll() {
        if (count == 0) {
            System.out.println("No records found.");
            return;
        }

        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    public static void searchById(Scanner sc) {
        System.out.print("Enter ID to search: ");
        int searchId = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].id == searchId) {
                System.out.println("Student Found:");
                students[i].display();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public static void calculateAverage() {
        if (count == 0) {
            System.out.println("No students available.");
            return;
        }

        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += students[i].marks;
        }

        double avg = sum / count;
        System.out.println("Average Marks = " + avg);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Record System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search by ID");
            System.out.println("4. Calculate Average Marks");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(sc); break;
                case 2: displayAll(); break;
                case 3: searchById(sc); break;
                case 4: calculateAverage(); break;
                case 5: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
