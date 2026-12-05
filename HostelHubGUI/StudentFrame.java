public class StudentFrame extends DataTableFrame {

    public StudentFrame() {

        super(
            "Student Management",

            new String[]{
                "Student ID",
                "Name",
                "Age",
                "Phone",
                "Address"
            },

            new String[][]{
                {"101", "Rahim", "20", "01711111111", "Dhaka"},
                {"102", "Karim", "21", "01822222222", "Chittagong"}
            }
        );
    }
}