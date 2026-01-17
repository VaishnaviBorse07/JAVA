package swingproject;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginFrame extends JFrame {

    JTextField username;
    JPasswordField password;

    public LoginFrame() {

        setTitle("Login");
        setSize(300,200);
        setLayout(new GridLayout(3,2));

        add(new JLabel("Username"));
        username = new JTextField();
        add(username);

        add(new JLabel("Password"));
        password = new JPasswordField();
        add(password);

        JButton loginBtn = new JButton("Login");
        add(loginBtn);

        loginBtn.addActionListener(e -> loginUser());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void loginUser() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT role FROM users WHERE username=? AND password=?");

            ps.setString(1, username.getText());
            ps.setString(2, new String(password.getPassword()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");
                new Dashboard(role);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}