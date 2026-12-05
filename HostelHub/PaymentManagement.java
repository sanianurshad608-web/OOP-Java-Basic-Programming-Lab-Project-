import java.util.ArrayList;
import java.util.Scanner;

public class PaymentManagement {

    public static void menu(ArrayList<Payment> payments,
                            ArrayList<Booking> bookings, Scanner sc) {

        System.out.println("\n1. Make Payment");
        System.out.println("2. View Payments");
        System.out.println("0. Back");

        int choice = Integer.parseInt(sc.nextLine());

        if (choice == 0) {
            BackOption.goBack(choice);
        }
        else if (choice == 1) {
            System.out.print("Enter Student ID: ");
            String id = sc.nextLine();

            for (Booking b : bookings) {
                if (b.getStudent().getStudentId().equals(id)) {
                    Payment p = new Payment(id, b.getRoom().getRent());
                    p.makePayment();
                    payments.add(p);
                    return;
                }
            }
            System.out.println("Booking not found!");
        }
        else if (choice == 2) {
            for (Payment p : payments) {
                p.displayPayment();
            }
        }
        else {
            System.out.println("Invalid choice!");
        }
    }
}
