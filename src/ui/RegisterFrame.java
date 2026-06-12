package ui;

import db.DBConnection;
import java.awt.*;
import java.sql.*;
import java.util.regex.Pattern;
import javax.swing.*;
import org.mindrot.jbcrypt.BCrypt;

public class RegisterFrame extends JFrame {

    private JTextField txtFullName;
    private JTextField txtUsername;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;
    private JCheckBox chkShowPassword;
    private JButton btnRegister;
    private JButton btnBack;

    public RegisterFrame() {
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Register - ProAuth");
        setSize(550, 710);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(new Color(248, 250, 252));

        JPanel cardPanel = new JPanel(null);
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBounds(45, 40, 440, 600);
        cardPanel.setBorder(BorderFactory.createLineBorder(new Color(198, 198, 205), 1));

        JLabel lblTitle = new JLabel("Create an account");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(new Color(11, 28, 48));
        lblTitle.setBounds(40, 30, 360, 40);
        cardPanel.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Fill in the details below to get started");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblSubtitle.setForeground(new Color(69, 70, 77));
        lblSubtitle.setBounds(40, 75, 360, 25);
        cardPanel.add(lblSubtitle);

        JLabel lblFullName = new JLabel("Full Name");
        lblFullName.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblFullName.setForeground(new Color(11, 28, 48));
        lblFullName.setBounds(40, 120, 360, 20);
        cardPanel.add(lblFullName);

        txtFullName = new JTextField();
        txtFullName.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtFullName.setBackground(new Color(248, 249, 255));
        txtFullName.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 198, 205)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtFullName.setBounds(40, 145, 360, 40);
        cardPanel.add(txtFullName);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUsername.setForeground(new Color(11, 28, 48));
        lblUsername.setBounds(40, 195, 360, 20);
        cardPanel.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtUsername.setBackground(new Color(248, 249, 255));
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 198, 205)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtUsername.setBounds(40, 220, 360, 40);
        cardPanel.add(txtUsername);

        JLabel lblEmail = new JLabel("Email address");
        lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblEmail.setForeground(new Color(11, 28, 48));
        lblEmail.setBounds(40, 270, 360, 20);
        cardPanel.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtEmail.setBackground(new Color(248, 249, 255));
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 198, 205)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtEmail.setBounds(40, 295, 360, 40);
        cardPanel.add(txtEmail);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblPassword.setForeground(new Color(11, 28, 48));
        lblPassword.setBounds(40, 345, 360, 20);
        cardPanel.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtPassword.setBackground(new Color(248, 249, 255));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 198, 205)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtPassword.setBounds(40, 370, 360, 40);
        cardPanel.add(txtPassword);

        JLabel lblConfirm = new JLabel("Confirm Password");
        lblConfirm.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblConfirm.setForeground(new Color(11, 28, 48));
        lblConfirm.setBounds(40, 420, 360, 20);
        cardPanel.add(lblConfirm);

        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtConfirmPassword.setBackground(new Color(248, 249, 255));
        txtConfirmPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 198, 205)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtConfirmPassword.setBounds(40, 445, 360, 40);
        cardPanel.add(txtConfirmPassword);

        chkShowPassword = new JCheckBox("Show Password");
        chkShowPassword.setBackground(Color.WHITE);
        chkShowPassword.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        chkShowPassword.setForeground(new Color(69, 70, 77));
        chkShowPassword.setBounds(35, 490, 150, 20);
        chkShowPassword.setFocusPainted(false);
        chkShowPassword.addActionListener(e -> {
            if (chkShowPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
                txtConfirmPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar('\u2022');
                txtConfirmPassword.setEchoChar('\u2022');
            }
        });
        cardPanel.add(chkShowPassword);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(40, 530, 170, 45);
        btnRegister.setBackground(Color.WHITE);
        btnRegister.setForeground(Color.BLACK);
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegister.setFocusPainted(false);
        btnRegister.setBorder(BorderFactory.createLineBorder(new Color(118, 119, 125), 1));
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegister.addActionListener(e -> registerUser());
        cardPanel.add(btnRegister);

        btnBack = new JButton("Login");
        btnBack.setBounds(230, 530, 170, 45);
        btnBack.setBackground(Color.WHITE);
        btnBack.setForeground(new Color(11, 28, 48));
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBack.setFocusPainted(false);
        btnBack.setBorder(BorderFactory.createLineBorder(new Color(118, 119, 125), 1));
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        cardPanel.add(btnBack);

        mainPanel.add(cardPanel);
        add(mainPanel);
    }

    private void registerUser() {

        String fullname = txtFullName.getText().trim();
        String username = txtUsername.getText().trim();
        String email = txtEmail.getText().trim();
        String password = String.valueOf(txtPassword.getPassword());
        String confirmPassword = String.valueOf(txtConfirmPassword.getPassword());

        if (fullname.isEmpty() ||
                username.isEmpty() ||
                email.isEmpty() ||
                password.isEmpty() ||
                confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "All fields are required.");
            return;
        }

        String emailPattern =
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        if (!Pattern.matches(emailPattern, email)) {
            JOptionPane.showMessageDialog(this,
                    "Invalid email format.");
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this,
                    "Password must be at least 6 characters.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this,
                    "Passwords do not match.");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            String checkQuery =
                    "SELECT email FROM users WHERE email=?";

            PreparedStatement check =
                    con.prepareStatement(checkQuery);

            check.setString(1, email);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this,
                        "Email already exists.");

                rs.close();
                check.close();
                con.close();
                return;
            }

            rs.close();
            check.close();

            String hashedPassword =
                    BCrypt.hashpw(password, BCrypt.gensalt());

            String insertQuery =
                    "INSERT INTO users(fullname,username,email,password) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(insertQuery);

            ps.setString(1, fullname);
            ps.setString(2, username);
            ps.setString(3, email);
            ps.setString(4, hashedPassword);

            int result = ps.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "Registration Successful!");

                clearFields();
            }

            ps.close();
            con.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Database Error:\n" + ex.getMessage());
        }
    }

    private void clearFields() {
        txtFullName.setText("");
        txtUsername.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        txtConfirmPassword.setText("");
        txtFullName.requestFocus();
    }
}