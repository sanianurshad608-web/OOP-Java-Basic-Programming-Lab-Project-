public class PaymentFrame extends DataTableFrame {

    public PaymentFrame() {

        super(
            "Payment Management",

            new String[]{
                "Payment ID",
                "Student Name",
                "Amount",
                "Payment Date",
                "Status"
            },

            new String[][]{
                {"P001", "Rahim", "5000", "01-12-2026", "Paid"},
                {"P002", "Karim", "4500", "02-12-2026", "Unpaid"}
            }
        );
    }
}