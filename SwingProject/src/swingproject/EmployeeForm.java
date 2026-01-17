package swingproject;

import javax.swing.*;
import java.sql.*;

public class EmployeeForm extends JFrame {

    JTextField id, name, dept, salary;
    JButton add, update, delete, view, clear;

    public EmployeeForm(String role) {

        setTitle("Employee Management - " + role);
        setSize(450, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("ID");
        JLabel l2 = new JLabel("Name");
        JLabel l3 = new JLabel("Department");
        JLabel l4 = new JLabel("Salary");

        id = new JTextField();
        name = new JTextField();
        dept = new JTextField();
        salary = new JTextField();

        add = new JButton("Add");
        update = new JButton("Update");
        delete = new JButton("Delete");
        view = new JButton("View");
        clear = new JButton("Clear");

        l1.setBounds(30, 20, 100, 25);
        id.setBounds(150, 20, 200, 25);

        l2.setBounds(30, 60, 100, 25);
        name.setBounds(150, 60, 200, 25);

        l3.setBounds(30, 100, 100, 25);
        dept.setBounds(150, 100, 200, 25);

        l4.setBounds(30, 140, 100, 25);
        salary.setBounds(150, 140, 200, 25);

        add.setBounds(30, 200, 80, 25);
        update.setBounds(120, 200, 80, 25);
        delete.setBounds(210, 200, 80, 25);
        view.setBounds(300, 200, 80, 25);
        clear.setBounds(170, 240, 100, 25);

        add(l1); add(id);
        add(l2); add(name);
        add(l3); add(dept);
        add(l4); add(salary);

        add(add); add(update); add(delete); add(view); add(clear);

        // ROLE BASED ACCESS
        if (!role.equalsIgnoreCase("ADMIN")) {
            add.setEnabled(false);
            update.setEnabled(false);
            delete.setEnabled(false);
        }

        add.addActionListener(e -> insert());
        update.addActionListener(e -> update());
        delete.addActionListener(e -> delete());
        view.addActionListener(e -> view());
        clear.addActionListener(e -> clearFields());

        setVisible(true);
    }

    void insert() {
        if (!validateFields()) return;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO employees(name, department, salary) VALUES (?, ?, ?)")) {

            ps.setString(1, name.getText());
            ps.setString(2, dept.getText());
            ps.setDouble(3, Double.parseDouble(salary.getText()));

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Employee Added");
            clearFields();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void update() {
        if (!validateFields()) return;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE employees SET name=?, department=?, salary=? WHERE emp_id=?")) {

            ps.setString(1, name.getText());
            ps.setString(2, dept.getText());
            ps.setDouble(3, Double.parseDouble(salary.getText()));
            ps.setInt(4, Integer.parseInt(id.getText()));

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Employee Updated");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void delete() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM employees WHERE emp_id=?")) {

            ps.setInt(1, Integer.parseInt(id.getText()));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Employee Deleted");
            clearFields();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void view() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT * FROM employees WHERE emp_id=?")) {

            ps.setInt(1, Integer.parseInt(id.getText()));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                name.setText(rs.getString("name"));
                dept.setText(rs.getString("department"));
                salary.setText(rs.getString("salary"));
            } else {
                JOptionPane.showMessageDialog(this, "Employee Not Found");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void clearFields() {
        id.setText("");
        name.setText("");
        dept.setText("");
        salary.setText("");
    }

    boolean validateFields() {
        if (name.getText().isEmpty() || dept.getText().isEmpty() || salary.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required");
            return false;
        }
        return true;
    }
}