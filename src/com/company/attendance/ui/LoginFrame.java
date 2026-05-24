package com.company.attendance.ui;

import javax.swing.*;

public class LoginFrame extends JFrame {
    public LoginFrame() {
        setTitle("Employee Attendance System - Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 50, 80, 25);
        panel.add(userLabel);

        JTextField userText = new JTextField();
        userText.setBounds(150, 50, 150, 25);
        panel.add(userText);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 90, 80, 25);
        panel.add(passLabel);

        JPasswordField passText = new JPasswordField();
        passText.setBounds(150, 90, 150, 25);
        panel.add(passText);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 130, 80, 25);
        loginButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Login Successful (Demo)");
            new DashboardFrame();
            dispose();
        });
        panel.add(loginButton);

        add(panel);
        setVisible(true);
    }
}