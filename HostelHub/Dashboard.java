
import java.util.ArrayList;

public class Dashboard {

    public static void display(
        ArrayList<Room> rooms,
        ArrayList<Student> students,
        ArrayList<Booking> bookings,
        ArrayList<Payment> payments
    ) {

        int available = 0;
        int booked = 0;

        for (Room room : rooms) {
            if (room.isAvailable()) {
                available++;
            } else {
                booked++;
            }
        }

        System.out.println("\n==================================");
        System.out.println("       HOSTEL HUB DASHBOARD");
        System.out.println("==================================");

        System.out.println("Total Rooms      : " + rooms.size());
        System.out.println("Available Rooms  : " + available);
        System.out.println("Booked Rooms     : " + booked);
        System.out.println("Total Students   : " + students.size());
        System.out.println("Total Bookings   : " + bookings.size());
        System.out.println("Total Payments   : " + payments.size());

        System.out.println("==================================");
    }
}