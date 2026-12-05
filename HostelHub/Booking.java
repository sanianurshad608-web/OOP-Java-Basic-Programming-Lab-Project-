
public class Booking {

    private Student student;
    private Room room;

    public Booking(Student student, Room room) {
        this.student = student;
        this.room = room;
    }

    public Student getStudent() {
        return student;
    }

    public Room getRoom() {
        return room;
    }

    public void displayBooking() {
        System.out.println("Student Name: " + student.getName());
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Monthly Rent: " + room.getRent());
    }
}