import models.Student;
import service.StudentManager;
import util.FileHandler;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Export to CSV");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: "); int id = sc.nextInt();
                    System.out.print("Enter Name: "); sc.nextLine(); String name = sc.nextLine();
                    System.out.print("Enter Age: "); int age = sc.nextInt();
                    System.out.print("Enter number of subjects: "); int n = sc.nextInt();
                    double[] marks = new double[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print("Enter mark " + (i+1) + ": ");
                        marks[i] = sc.nextDouble();
                    }
                    manager.addStudent(new Student(id, name, age, marks));
                }
                case 2 -> manager.viewAll();
                case 3 -> {
                    System.out.print("Enter ID to update: "); int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new name: "); String name = sc.nextLine();
                    System.out.print("Enter new age: "); int age = sc.nextInt();
                    manager.updateStudent(id, name, age);
                }
                case 4 -> {
                    System.out.print("Enter ID to delete: "); int id = sc.nextInt();
                    if (manager.deleteStudent(id)) System.out.println("Deleted.");
                    else System.out.println("Not found.");
                }
                case 5 -> FileHandler.exportToCSV(manager.getAll(), "data/students.csv");
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
