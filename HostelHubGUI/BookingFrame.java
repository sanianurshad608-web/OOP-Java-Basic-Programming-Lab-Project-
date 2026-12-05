public class BookingFrame extends DataTableFrame {

    public BookingFrame() {

        super(
            "Booking Management",

            new String[]{
                "Booking ID",
                "Student Name",
                "Room Number",
                "Booking Date",
                "Status"
            },

            new String[][]{
                {"B001", "Rahim", "101", "01-12-2026", "Confirmed"},
                {"B002", "Karim", "102", "02-12-2026", "Pending"}
            }
        );
    }
}