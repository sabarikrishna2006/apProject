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
                new EmptyBorder(40, 40, 40, 40)));

        // Title - Centered
        JLabel title = new JLabel("Maintenance Mode");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 20));
        title.setForeground(new Color(60, 60, 60));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(title, BorderLayout.CENTER);
        topPanel.setBorder(new EmptyBorder(0, 0, 40, 0));
        card.add(topPanel, BorderLayout.NORTH);

        // Status display - Centered
        JPanel statusPanel = new JPanel();
        statusPanel.setLayout(new BoxLayout(statusPanel, BoxLayout.Y_AXIS));
        statusPanel.setOpaque(false);
        statusPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel statusTitle = new JLabel("Current Status");
        statusTitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        statusTitle.setForeground(new Color(100, 100, 100));
        statusTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        statusTitle.setBorder(new EmptyBorder(0, 0, 16, 0));

        statusLabel = new JLabel("OFF");
        statusLabel.setFont(new Font("Segoe UI Semibold", Font.BOLD, 48));
        statusLabel.setForeground(new Color(76, 175, 80));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statusLabel.setBorder(new EmptyBorder(0, 0, 32, 0));

        JLabel description = new JLabel("<html><div style='text-align: center; width: 550px; line-height: 1.6;'>" +
                "When Maintenance Mode is <b>ON</b>, students and instructors can view data but cannot make any changes "
                +
                "(register/drop courses, enter grades, etc.). Only administrators can modify data during maintenance.</div></html>");
        description.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        description.setForeground(new Color(120, 120, 120));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);
        description.setHorizontalAlignment(SwingConstants.CENTER);

        statusPanel.add(statusTitle);
        statusPanel.add(statusLabel);
        statusPanel.add(description);

        // Center the status panel
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        centerWrapper.add(statusPanel, gbc);
        card.add(centerWrapper, BorderLayout.CENTER);

        // Toggle button - Centered
        toggleBtn = new JButton("Turn Maintenance Mode ON");
        styleToggleButton(toggleBtn);
        toggleBtn.addActionListener(e -> toggleMaintenanceMode());

        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(new EmptyBorder(40, 0, 0, 0));
        GridBagConstraints btnGbc = new GridBagConstraints();
        btnGbc.gridx = 0;
        btnGbc.gridy = 0;
        buttonPanel.add(toggleBtn, btnGbc);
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

        // Force repaint to update button hover state
        toggleBtn.repaint();

        // TODO: Save maintenance mode state to database
    }

    private void styleToggleButton(JButton btn) {
        btn.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(14, 32, 14, 32));
        btn.setPreferredSize(new Dimension(280, 50));

        // Add hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (btn.getBackground().equals(new Color(0, 120, 255))) {
                    btn.setBackground(new Color(0, 100, 220));
                } else if (btn.getBackground().equals(new Color(220, 53, 69))) {
                    btn.setBackground(new Color(200, 35, 51));
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (maintenanceMode) {
                    btn.setBackground(new Color(220, 53, 69));
                } else {
                    btn.setBackground(new Color(0, 120, 255));
                }
            }
        });
    }
}
