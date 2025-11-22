package edu.univ.erp.ui.Admin;

import edu.univ.erp.ui.AdminDashboardUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MaintenancePanel extends JPanel {

    private AdminDashboardUI parent;
    private JLabel statusLabel;
    private JButton toggleBtn;
    private boolean maintenanceMode = false; // TODO: Load from backend

    public MaintenancePanel(AdminDashboardUI parent) {
        this.parent = parent;
        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(0, 20, 20, 20));

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(16, 18, 18, 18)
        ));

        // Title
        JLabel title = new JLabel("Maintenance Mode");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));
        title.setBorder(new EmptyBorder(0, 0, 8, 0));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(title, BorderLayout.WEST);
        topPanel.setBorder(new EmptyBorder(0, 0, 20, 0));
        card.add(topPanel, BorderLayout.NORTH);

        // Status display
        JPanel statusPanel = new JPanel();
        statusPanel.setLayout(new BoxLayout(statusPanel, BoxLayout.Y_AXIS));
        statusPanel.setOpaque(false);
        statusPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel statusTitle = new JLabel("Current Status:");
        statusTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusTitle.setForeground(new Color(90, 90, 90));

        statusLabel = new JLabel("OFF");
        statusLabel.setFont(new Font("Segoe UI Semibold", Font.BOLD, 24));
        statusLabel.setForeground(new Color(76, 175, 80));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel("<html><div style='text-align: center; width: 400px;'>" +
                "When Maintenance Mode is ON, students and instructors can view data but cannot make any changes " +
                "(register/drop courses, enter grades, etc.). Only administrators can modify data during maintenance.</div></html>");
        description.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        description.setForeground(new Color(120, 120, 120));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        statusPanel.add(statusTitle);
        statusPanel.add(Box.createVerticalStrut(10));
        statusPanel.add(statusLabel);
        statusPanel.add(Box.createVerticalStrut(20));
        statusPanel.add(description);

        card.add(statusPanel, BorderLayout.CENTER);

        // Toggle button
        toggleBtn = new JButton("Turn Maintenance Mode ON");
        styleToggleButton(toggleBtn);
        toggleBtn.addActionListener(e -> toggleMaintenanceMode());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(new EmptyBorder(20, 0, 0, 0));
        buttonPanel.add(toggleBtn);
        card.add(buttonPanel, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    private void toggleMaintenanceMode() {
        maintenanceMode = !maintenanceMode;

        if (maintenanceMode) {
            statusLabel.setText("ON");
            statusLabel.setForeground(new Color(255, 140, 0));
            toggleBtn.setText("Turn Maintenance Mode OFF");
            toggleBtn.setBackground(new Color(220, 53, 69));
            parent.setMaintenanceBannerVisible(true);
            JOptionPane.showMessageDialog(this,
                    "Maintenance Mode is now ON.\n\nStudents and instructors can view but cannot make changes.",
                    "Maintenance Mode Enabled",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            statusLabel.setText("OFF");
            statusLabel.setForeground(new Color(76, 175, 80));
            toggleBtn.setText("Turn Maintenance Mode ON");
            toggleBtn.setBackground(new Color(0, 120, 255));
            parent.setMaintenanceBannerVisible(false);
            JOptionPane.showMessageDialog(this,
                    "Maintenance Mode is now OFF.\n\nNormal operations resumed.",
                    "Maintenance Mode Disabled",
                    JOptionPane.INFORMATION_MESSAGE);
        }

        // TODO: Save maintenance mode state to database
    }

    private void styleToggleButton(JButton btn) {
        btn.setFont(new Font("Segoe UI Semibold", Font.BOLD, 14));
        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(12, 24, 12, 24));
        btn.setPreferredSize(new Dimension(250, 45));
    }
}

