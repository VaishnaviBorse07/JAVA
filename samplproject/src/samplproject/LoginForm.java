package samplproject;

import javax.swing.*;
import java.awt.event.*;

public class LoginForm extends JFrame implements ActionListener {

    JLabel l1, l2;
    JTextField tf;
    JPasswordField pf;
    JButton login;

    public LoginForm() {

        setTitle("Login");
        setSize(350, 200);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l1 = new JLabel("Username:");
        l2 = new JLabel("Password:");

        tf = new JTextField();
        pf = new JPasswordField();

        login = new JButton("Login");

        l1.setBounds(40, 30, 80, 25);
        tf.setBounds(130, 30, 150, 25);

        l2.setBounds(40, 70, 80, 25);
        pf.setBounds(130, 70, 150, 25);

        login.setBounds(120, 120, 80, 25);

        add(l1);
        add(tf);
        add(l2);
        add(pf);
        add(login);

        login.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String user = tf.getText();
        String pass = new String(pf.getPassword());

        // simple validation
        if (user.equals("admin") && pass.equals("1234")) {
            new WelcomePage(user);
            dispose(); // close login page
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password");
        }
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}

