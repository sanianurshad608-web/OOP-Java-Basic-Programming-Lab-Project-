public class RoomFrame extends DataTableFrame {

    public RoomFrame() {

        super(
            "Room Management",

            new String[]{
                "Room ID",
                "Room Number",
                "Room Type",
                "Capacity",
                "Status"
            },

            new String[][]{
                {"1", "101", "Single", "1", "Available"},
                {"2", "102", "Double", "2", "Occupied"},
                {"3", "103", "Single", "1", "Available"}
            }
        );
    }
}