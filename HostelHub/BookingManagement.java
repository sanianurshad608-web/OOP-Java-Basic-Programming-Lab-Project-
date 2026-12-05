import java.util.ArrayList;
import java.util.Scanner;

public class BookingManagement {

    public static void menu(ArrayList<Booking> bookings,
                            ArrayList<Student> students,
                            ArrayList<Room> rooms,
                            Scanner sc) {

        while (true) {
            System.out.println("\n===== BOOKING MANAGEMENT =====");
            System.out.println("1. Book Room");
            System.out.println("2. View Bookings");
            System.out.println("3. Cancel Booking");
            System.out.println("0. Back");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (BackOption.goBack(choice)) {
                return;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    String id = sc.nextLine();

                    Student student = null;
                    for (Student s : students) {
                        if (s.getStudentId().equals(id)) {
                            student = s;
                            break;
                        }
                    }

                    if (student == null) {
                        System.out.println("Student not found!");
                        break;
                    }

                    boolean alreadyBooked = false;
                    for (Booking b : bookings) {
                        if (b.getStudent().getStudentId().equals(id)) {
                            alreadyBooked = true;
                            break;
                        }
                    }

                    if (alreadyBooked) {
                        System.out.println("Student already has a booking!");
                        break;
                    }

                    System.out.print("Enter Room Number: ");
                    int roomNo = Integer.parseInt(sc.nextLine());

                    Room selectedRoom = null;
                    for (Room r : rooms) {
                        if (r.getRoomNumber() == roomNo && r.isAvailable()) {
                            selectedRoom = r;
                            break;
                        }
                    }

                    if (selectedRoom == null) {
                        System.out.println("Room not available!");
                    } else {
                        bookings.add(new Booking(student, selectedRoom));
                        selectedRoom.bookRoom();
                        System.out.println("Room booked successfully!");
                    }
                    break;

                case 2:
                    if (bookings.isEmpty()) {
                        System.out.println("No bookings found!");
                    } else {
                        for (Booking b : bookings) {
                            b.displayBooking();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    String cancelId = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < bookings.size(); i++) {
                        Booking b = bookings.get(i);

                        if (b.getStudent().getStudentId().equals(cancelId)) {
                            b.getRoom().releaseRoom();
                            bookings.remove(i);
                            found = true;
                            System.out.println("Booking cancelled!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Booking not found!");
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
