package swingproject;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard(String role) {

        setTitle("Dashboard - " + role);
        setSize(400,200);
        setLayout(new FlowLayout());
        JButton manageBtn = new JButton("Manage Employees");
        JButton logoutBtn = new JButton("Logout");

        add(manageBtn);
        add(logoutBtn);

        manageBtn.addActionListener(e ->
            new EmployeeForm(role)
        );

        logoutBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }
}