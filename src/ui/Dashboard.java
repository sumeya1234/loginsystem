package ui;

import java.awt.*;
import javax.swing.*;

public class Dashboard extends JFrame {

    private JLabel lblWelcome;
    private JLabel lblEmail;
    private JButton btnLogout;

    public Dashboard(String email) {
        initializeUI(email);
    }

    private void initializeUI(String email) {
        setTitle("Dashboard - ProAuth");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(new Color(248, 250, 252));

        JPanel cardPanel = new JPanel(null);
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBounds(35, 40, 420, 280);
        cardPanel.setBorder(BorderFactory.createLineBorder(new Color(198, 198, 205), 1));

        lblWelcome = new JLabel("Welcome");
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblWelcome.setForeground(new Color(11, 28, 48));
        lblWelcome.setHorizontalAlignment(SwingConstants.CENTER);
        lblWelcome.setBounds(20, 40, 380, 40);
        cardPanel.add(lblWelcome);

        lblEmail = new JLabel("Logged in as: " + email);
        lblEmail.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblEmail.setForeground(new Color(69, 70, 77));
        lblEmail.setHorizontalAlignment(SwingConstants.CENTER);
        lblEmail.setBounds(20, 100, 380, 30);
        cardPanel.add(lblEmail);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(60, 180, 300, 45);
        btnLogout.setBackground(Color.WHITE);
        btnLogout.setForeground(Color.BLACK);
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogout.setFocusPainted(false);
        btnLogout.setBorder(BorderFactory.createLineBorder(new Color(118, 119, 125), 1));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        cardPanel.add(btnLogout);
        mainPanel.add(cardPanel);
        add(mainPanel);
    }
}