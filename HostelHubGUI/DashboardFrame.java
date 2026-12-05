import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Hostel Hub Dashboard");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 80, 25, 80));
        panel.setBackground(new Color(235, 242, 250));

        JLabel title = new JLabel("HOSTEL HUB DASHBOARD",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 24));

        JButton student = new JButton("Student Management");
        JButton room = new JButton("Room Management");
        JButton booking = new JButton("Booking Management");
        JButton payment = new JButton("Payment Management");

        panel.add(title);
        panel.add(student);
        panel.add(room);
        panel.add(booking);
        panel.add(payment);

        student.addActionListener(e -> new StudentFrame());
        room.addActionListener(e -> new RoomFrame());
        booking.addActionListener(e -> new BookingFrame());
        payment.addActionListener(e -> new PaymentFrame());

        add(panel);
        setVisible(true);
    }
}