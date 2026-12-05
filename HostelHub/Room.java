
public class Room {

    private int roomNumber;
    private int capacity;
    private double rent;
    private boolean available;

    public Room(int roomNumber, int capacity, double rent) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.rent = rent;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getRent() {
        return rent;
    }

    public boolean isAvailable() {
        return available;
    }

    public void bookRoom() {
        available = false;
    }

    public void releaseRoom() {
        available = true;
    }

    public void displayRoomInfo() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Capacity: " + capacity);
        System.out.println("Monthly Rent: " + rent);
        System.out.println("Status: " +
            (available ? "Available" : "Booked"));
    }
}