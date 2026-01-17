package samplproject;

import javax.swing.*;
import java.awt.event.*;

public class WelcomePage extends JFrame implements ActionListener {

    JLabel welcome;
    JButton logout;

    public WelcomePage(String username) {

        setTitle("Welcome");
        setSize(350, 200);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        welcome = new JLabel("Hello, " + username + " 👋");
        logout = new JButton("Logout");

        welcome.setBounds(90, 40, 200, 30);
        logout.setBounds(120, 100, 90, 25);

        add(welcome);
        add(logout);

        logout.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        new LoginForm(); // go back to login
        dispose();       // close welcome page
    }
}

