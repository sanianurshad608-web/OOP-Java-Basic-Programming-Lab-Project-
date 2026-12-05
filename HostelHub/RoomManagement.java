import java.util.ArrayList;
import java.util.Scanner;

public class RoomManagement {

    public static void menu(ArrayList<Room> rooms, Scanner sc) {

        while (true) {
            System.out.println("\n===== ROOM MANAGEMENT =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Add Room");
            System.out.println("0. Back");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (BackOption.goBack(choice)) {
                return;
            }

            switch (choice) {

                case 1:
                    for (Room r : rooms) {
                        r.displayRoomInfo();
                    }
                    break;

                case 2:
                    System.out.print("Enter Room Number: ");
                    int number = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Capacity: ");
                    int capacity = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Monthly Rent: ");
                    double rent = Double.parseDouble(sc.nextLine());

                    rooms.add(new Room(number, capacity, rent));
                    System.out.println("Room added successfully!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
