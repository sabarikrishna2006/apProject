package edu.univ.erp.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class LoginUI extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginUI() {
        setTitle("ERP Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 600));

        // --- Split main panel ---
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        add(mainPanel);

        // ===========================
        // LEFT SIDE - Image background
        // ===========================
        java.net.URL imageUrl = getClass().getClassLoader().getResource("login_bg.jpg");

        ImageIcon bgIcon = null;
        if (imageUrl != null) {
            bgIcon = new ImageIcon(imageUrl);
        } else {
            java.io.File imageFile = new java.io.File("src/main/resources/login_bg.jpg");
            if (imageFile.exists()) {
                bgIcon = new ImageIcon(imageFile.getAbsolutePath());
            } else {
                System.err.println("Warning: Could not find login_bg.jpg");
            }
        }

        JLabel imageLabel;
        if (bgIcon != null) {
            Image scaled = bgIcon.getImage().getScaledInstance(1000, 1000, Image.SCALE_SMOOTH);
            imageLabel = new JLabel(new ImageIcon(scaled));
        } else {
            imageLabel = new JLabel();
            imageLabel.setOpaque(true);
            imageLabel.setBackground(new Color(0, 90, 180));
        }

        imageLabel.setLayout(new GridBagLayout());

        JPanel overlayPanel = new JPanel();
        overlayPanel.setBackground(new Color(0, 0, 0, 80));
        overlayPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        overlayPanel.setLayout(new BoxLayout(overlayPanel, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel("Welcome to ERP");
        welcome.setFont(new Font("Segoe UI Semibold", Font.BOLD, 30));
        welcome.setForeground(Color.WHITE);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtext = new JLabel("Login to explore your dashboard");
        subtext.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtext.setForeground(Color.WHITE);
        subtext.setAlignmentX(Component.CENTER_ALIGNMENT);

        overlayPanel.add(welcome);
        overlayPanel.add(Box.createVerticalStrut(10));
        overlayPanel.add(subtext);

        imageLabel.add(overlayPanel, new GridBagConstraints());
        mainPanel.add(imageLabel);

        // ===========================
        // RIGHT SIDE - Login form
        // ===========================
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Sign in to your ERP account", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 26));
        title.setForeground(new Color(0, 90, 180));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        rightPanel.add(title, gbc);

        // ===========================
        // Email label + field
        // ===========================
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        JLabel emailIcon = new JLabel("\uD83D\uDCE7"); // 📧 emoji
        emailIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        emailIcon.setHorizontalAlignment(SwingConstants.RIGHT);
        rightPanel.add(emailIcon, gbc);

        gbc.gridx = 1;
        emailField = new JTextField(20);
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        emailField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        addPlaceholder(emailField, "Enter email");
        rightPanel.add(emailField, gbc);

        // ===========================
        // Password field
        // ===========================
        gbc.gridy = 2;
        gbc.gridx = 0;
        JLabel lockIcon = new JLabel("\uD83D\uDD12"); // 🔒 emoji
        lockIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        lockIcon.setHorizontalAlignment(SwingConstants.RIGHT);
        rightPanel.add(lockIcon, gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        addPasswordPlaceholder(passwordField, "Enter password"); // ✅ ADDED
        rightPanel.add(passwordField, gbc);

        // Forgot password
        gbc.gridy = 3;
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel forgot = new JLabel("<html><a href='#'>Forgot password?</a></html>");
        forgot.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        forgot.setForeground(new Color(0, 90, 180));
        rightPanel.add(forgot, gbc);

        // ===========================
        // Continue button
        // ===========================
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(12, 50, 10, 0); // move right 50px

        JButton loginBtn = new JButton("CONTINUE");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginBtn.setBackground(new Color(0, 120, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setPreferredSize(new Dimension(200, 40));
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginBtn.addActionListener(e -> {
            // Dummy login logic for demo
            String email = emailField.getText();
            // In a real app, you'd authenticate against DB

            // Fetch student (mock or real)
            // For now, let's fetch a student by ID 1 or create a dummy one if DB fails
            edu.univ.erp.service.StudentService service = new edu.univ.erp.service.StudentService();
            // Assuming user_id 1 exists or we use a mock
            edu.univ.erp.database.StudentDAO dao = new edu.univ.erp.database.StudentDAO();
            edu.univ.erp.domain.Student student = dao.getStudentByUserId(1);

            if (student == null) {
                // Fallback mock if DB is empty or connection fails
                student = new edu.univ.erp.domain.Student(1, "2023001", "Soumil", "Jain", "soumil@example.com", "CSE",
                        2);
            }

            new StudentDashboardUI(student).setVisible(true);
            dispose();
        });

        rightPanel.add(loginBtn, gbc);

        // Footer
        gbc.gridy = 5;
        JLabel footer = new JLabel("© University ERP System 2025", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footer.setForeground(new Color(150, 150, 150));
        rightPanel.add(footer, gbc);

        mainPanel.add(rightPanel);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginUI::new);
    }

    // ===========================
    // Placeholder helper
    // ===========================
    private void addPlaceholder(JTextField field, String placeholder) {
        field.setText(placeholder);
        field.setForeground(new Color(160, 160, 160));

        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(new Color(160, 160, 160));
                }
            }
        });
    }

    // ===========================
    // Password placeholder helper
    // ===========================
    private void addPasswordPlaceholder(JPasswordField field, String placeholder) {
        field.setEchoChar((char) 0); // show text instead of bullets for placeholder
        field.setText(placeholder);
        field.setForeground(new Color(160, 160, 160));

        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                String current = new String(field.getPassword());
                if (current.equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                    field.setEchoChar('•'); // start masking when user types
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                String current = new String(field.getPassword());
                if (current.isEmpty()) {
                    field.setEchoChar((char) 0); // show text again
                    field.setText(placeholder);
                    field.setForeground(new Color(160, 160, 160));
                }
            }
        });
    }

}
