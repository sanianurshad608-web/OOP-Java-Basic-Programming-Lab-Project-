import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    JTextField username;
    JPasswordField password;

    public LoginFrame() {

        setTitle("Hostel Hub - Login");
        setSize(420, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(235, 242, 250));

        JLabel title = new JLabel("HOSTEL HUB");
        title.setBounds(110, 30, 220, 40);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(30, 60, 100));
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(60, 110, 100, 30);
        panel.add(userLabel);

        username = new JTextField();
        username.setBounds(160, 110, 180, 30);
        panel.add(username);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(60, 160, 100, 30);
        panel.add(passLabel);

        password = new JPasswordField();
        password.setBounds(160, 160, 180, 30);
        panel.add(password);

        JButton login = new JButton("LOGIN");
        login.setBounds(150, 220, 120, 35);
        panel.add(login);

        login.addActionListener(e -> {

            String user = username.getText();
            String pass = new String(password.getPassword());

            if (user.equals("admin") && pass.equals("1234")) {

                JOptionPane.showMessageDialog(this,
                        "Login Successful!");

                new DashboardFrame();
                dispose();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password!");
            }
        });

        add(panel);
        setVisible(true);
    }
}