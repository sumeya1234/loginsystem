package ui;

import db.DBConnection;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import org.mindrot.jbcrypt.BCrypt;

public class LoginFrame extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JCheckBox chkShowPassword;
    private JButton btnLogin, btnRegister;

    public LoginFrame() {
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Login");
        setSize(550, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(new Color(248, 250, 252));

        JPanel cardPanel = new JPanel(null);
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBounds(45, 50, 440, 510);
        cardPanel.setBorder(BorderFactory.createLineBorder(new Color(198, 198, 205), 1));

        JLabel lblTitle = new JLabel("Welcome back");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(new Color(11, 28, 48));
        lblTitle.setBounds(40, 40, 360, 40);
        cardPanel.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Enter your credentials to access your account");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblSubtitle.setForeground(new Color(69, 70, 77));
        lblSubtitle.setBounds(40, 90, 360, 25);
        cardPanel.add(lblSubtitle);

        JLabel lblEmail = new JLabel("Email address");
        lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblEmail.setForeground(new Color(11, 28, 48));
        lblEmail.setBounds(40, 140, 360, 20);
        cardPanel.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtEmail.setBackground(new Color(248, 249, 255));
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 198, 205)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtEmail.setBounds(40, 165, 360, 45);
        cardPanel.add(txtEmail);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblPassword.setForeground(new Color(11, 28, 48));
        lblPassword.setBounds(40, 230, 150, 20);
        cardPanel.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtPassword.setBackground(new Color(248, 249, 255));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 198, 205)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtPassword.setBounds(40, 255, 360, 45);
        cardPanel.add(txtPassword);

        chkShowPassword = new JCheckBox("Show Password");
        chkShowPassword.setBackground(Color.WHITE);
        chkShowPassword.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        chkShowPassword.setForeground(new Color(69, 70, 77));
        chkShowPassword.setBounds(35, 305, 150, 20);
        chkShowPassword.setFocusPainted(false);
        chkShowPassword.addActionListener(e -> {
            if (chkShowPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar('\u2022');
            }
        });
        cardPanel.add(chkShowPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(40, 345, 360, 45);
        btnLogin.setBackground(Color.WHITE);
        btnLogin.setForeground(Color.BLACK);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(BorderFactory.createLineBorder(new Color(118, 119, 125), 1));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.addActionListener(e -> loginUser());
        cardPanel.add(btnLogin);

        JLabel lblOr = new JLabel("or", SwingConstants.CENTER);
        lblOr.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblOr.setForeground(new Color(118, 119, 125));
        lblOr.setBounds(40, 400, 360, 20);
        cardPanel.add(lblOr);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(40, 430, 360, 45);
        btnRegister.setBackground(Color.WHITE);
        btnRegister.setForeground(new Color(11, 28, 48));
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegister.setFocusPainted(false);
        btnRegister.setBorder(BorderFactory.createLineBorder(new Color(118, 119, 125), 1));
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegister.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
            dispose();
        });
        cardPanel.add(btnRegister);

        mainPanel.add(cardPanel);
        add(mainPanel);
    }

    private void loginUser() {
        String email = txtEmail.getText().trim();
        String password = String.valueOf(txtPassword.getPassword());

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email is required.");
            return;
        }

        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Password is required.");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT password FROM users WHERE email=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String hashedPassword = rs.getString("password");
                if (BCrypt.checkpw(password, hashedPassword)) {
                    JOptionPane.showMessageDialog(this, "Login Successful!");
                    new Dashboard(email).setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid email or password.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid email or password.");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error:\n" + ex.getMessage());
        }
    }
}