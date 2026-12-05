public class Payment {

    private String studentId;
    private double amount;
    private boolean paid;

    public Payment(String studentId, double amount) {
        this.studentId = studentId;
        this.amount = amount;
        this.paid = false;
    }

    public String getStudentId() {
        return studentId;
    }

    public boolean isPaid() {
        return paid;
    }

    public void makePayment() {
        paid = true;
        System.out.println("Payment Successful!");
    }

    public void displayPayment() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Amount: " + amount);
        System.out.println("Status: " +
            (paid ? "Paid" : "Unpaid"));
    }
}
