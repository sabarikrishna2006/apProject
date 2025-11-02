package main.java.edu.univ.erp.ui;
import javax.swing.*;
import java.awt.*;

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
        // Try loading from classpath (works when packaging)
        java.net.URL imageUrl = getClass().getClassLoader().getResource("login_bg.jpg");

        ImageIcon bgIcon;
        if (imageUrl != null) {
            bgIcon = new ImageIcon(imageUrl);
        } else {
            // Fallback: load directly from src if running locally
            bgIcon = new ImageIcon("src/main/resources/login_bg.jpg");
        }

        // Scale smoothly to fit panel size later
        Image scaled = bgIcon.getImage().getScaledInstance(1000, 1000, Image.SCALE_SMOOTH);
        bgIcon = new ImageIcon(scaled);

        bgIcon = new ImageIcon(scaled);

        JLabel imageLabel = new JLabel(bgIcon);
        imageLabel.setLayout(new GridBagLayout());

        // Add overlay text
        JPanel overlayPanel = new JPanel();
        overlayPanel.setBackground(new Color(0, 0, 0, 80)); // semi-transparent dark overlay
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
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        rightPanel.add(title, gbc);

        // Email label + field
        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        JLabel emailIcon = new JLabel("\uD83D\uDCE7"); // 📧 emoji
        emailIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        emailIcon.setHorizontalAlignment(SwingConstants.RIGHT);
        rightPanel.add(emailIcon, gbc);

        gbc.gridx = 1;
        emailField = new JTextField(20);
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        emailField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        rightPanel.add(emailField, gbc);

        // Password label + field
        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lockIcon = new JLabel("\uD83D\uDD12"); // 🔒 emoji
        lockIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        lockIcon.setHorizontalAlignment(SwingConstants.RIGHT);
        rightPanel.add(lockIcon, gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        rightPanel.add(passwordField, gbc);

        // Forgot password
        gbc.gridy = 3; gbc.gridx = 1; gbc.anchor = GridBagConstraints.EAST;
        JLabel forgot = new JLabel("<html><a href='#'>Forgot password?</a></html>");
        forgot.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        forgot.setForeground(new Color(0, 90, 180));
        rightPanel.add(forgot, gbc);

        // Continue button
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        JButton loginBtn = new JButton("CONTINUE");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginBtn.setBackground(new Color(0, 120, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setPreferredSize(new Dimension(200, 40));
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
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
}
