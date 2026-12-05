import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {

    public static void menu(ArrayList<Student> students, Scanner sc) {

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("0. Back");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (BackOption.goBack(choice)) {
                return;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Student ID: ");
                    String id = sc.nextLine();

                    students.add(new Student(name, phone, id));
                    System.out.println("Student added!");
                    break;

                case 2:
                    for (Student s : students) {
                        s.displayInfo();
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    String searchId = sc.nextLine();

                    for (Student s : students) {
                        if (s.getStudentId().equals(searchId)) {
                            s.displayInfo();
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}