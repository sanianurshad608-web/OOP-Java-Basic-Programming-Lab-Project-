import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Room> rooms = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();
        ArrayList<Payment> payments = new ArrayList<>();

        rooms.add(new Room(101, 2, 3500));
        rooms.add(new Room(102, 3, 4000));
        rooms.add(new Room(103, 2, 4500));

        Login login = new Login();
        boolean loggedIn = false;

        login.displayLoginMessage();

        for (int i = 1; i <= 3; i++) {
            System.out.print("Username: ");
            String user = sc.nextLine();

            System.out.print("Password: ");
            String pass = sc.nextLine();

            if (login.authenticate(user, pass)) {
                loggedIn = true;
                System.out.println("Login Successful!");
                break;
            } else {
                System.out.println("Wrong Login!");
            }
        }

        if (!loggedIn) {
            System.out.println("Login Failed!");
            sc.close();
            return;
        }

        while (true) {

            Dashboard.display(rooms, students, bookings, payments);

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Student Management");
            System.out.println("2. Room Management");
            System.out.println("3. Booking Management");
            System.out.println("4. Payment Management");
            System.out.println("5. Logout");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    StudentManagement.menu(students, sc);
                    break;

                case 2:
                    RoomManagement.menu(rooms, sc);
                    break;

                case 3:
                    BookingManagement.menu(bookings, students, rooms, sc);
                    break;

                case 4:
                    PaymentManagement.menu(payments, bookings, sc);
                    break;

                case 5:
                    System.out.println("Logged Out!");
                    sc.close();
                    return;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
