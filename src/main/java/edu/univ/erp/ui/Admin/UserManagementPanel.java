package edu.univ.erp.ui.Admin;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class UserManagementPanel extends JPanel {

    private DefaultTableModel userModel;
    private JTable userTable;

    public UserManagementPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(0, 20, 20, 20));

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(16, 18, 18, 18)
        ));

        // Top panel with title and add button
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(new EmptyBorder(0, 0, 12, 0));

        JLabel title = new JLabel("User Management");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));

        JButton addUserBtn = new JButton("+ Add User");
        styleButton(addUserBtn);
        addUserBtn.addActionListener(e -> showAddUserDialog());

        topPanel.add(title, BorderLayout.WEST);
        topPanel.add(addUserBtn, BorderLayout.EAST);
        card.add(topPanel, BorderLayout.NORTH);

        // User table
        String[] cols = {"User ID", "Username", "Role", "Status", "Last Login"};
        userModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        // Sample data
        userModel.addRow(new Object[]{"USR001", "admin1", "Admin", "Active", "2024-11-22 10:30"});
        userModel.addRow(new Object[]{"USR002", "inst1", "Instructor", "Active", "2024-11-22 09:15"});
        userModel.addRow(new Object[]{"USR003", "stu1", "Student", "Active", "2024-11-21 14:20"});
        userModel.addRow(new Object[]{"USR004", "stu2", "Student", "Active", "2024-11-21 16:45"});

        userTable = new JTable(userModel);
        styleTable(userTable);

        JScrollPane scroll = new JScrollPane(userTable);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(248, 252, 255));
        card.add(scroll, BorderLayout.CENTER);

        // Bottom action buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(new EmptyBorder(12, 0, 0, 0));

        JButton editBtn = new JButton("Edit User");
        styleButton(editBtn);
        editBtn.addActionListener(e -> {
            int row = userTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a user first.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            showEditUserDialog(row);
        });

        JButton deleteBtn = new JButton("Delete User");
        styleButton(deleteBtn);
        deleteBtn.setBackground(new Color(220, 53, 69));
        deleteBtn.addActionListener(e -> {
            int row = userTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a user first.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String username = userTable.getValueAt(row, 1).toString();
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete user: " + username + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                userModel.removeRow(row);
                JOptionPane.showMessageDialog(this, "User deleted successfully.\n\n(TODO: connect backend)", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        bottomPanel.add(editBtn);
        bottomPanel.add(Box.createHorizontalStrut(10));
        bottomPanel.add(deleteBtn);
        card.add(bottomPanel, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    private void showAddUserDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New User", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        JTextField usernameField = new JTextField(15);
        panel.add(usernameField, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        JPasswordField passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);

        // Role
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Role:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"Student", "Instructor", "Admin"});
        panel.add(roleCombo, gbc);

        // Additional fields based on role (simplified)
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Roll No / Dept:"), gbc);
        gbc.gridx = 1;
        JTextField additionalField = new JTextField(15);
        panel.add(additionalField, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton saveBtn = new JButton("Save");
        styleButton(saveBtn);
        saveBtn.addActionListener(e -> {
            // TODO: Validate and save to backend
            JOptionPane.showMessageDialog(dialog, "User added successfully!\n\n(TODO: connect backend)", "Success", JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
        });
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dialog.dispose());
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        panel.add(buttonPanel, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showEditUserDialog(int row) {
        // Similar to add dialog but pre-filled
        JOptionPane.showMessageDialog(this, "Edit user functionality.\n\n(TODO: implement)", "Edit User", JOptionPane.INFORMATION_MESSAGE);
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.setBackground(new Color(248, 252, 255));
        table.setGridColor(new Color(230, 230, 230));
        table.setShowVerticalLines(false);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));
        header.setBackground(new Color(230, 242, 255));
        header.setForeground(new Color(30, 30, 30));
        header.setOpaque(true);

        DefaultTableCellRenderer headerCenter = new DefaultTableCellRenderer();
        headerCenter.setHorizontalAlignment(SwingConstants.CENTER);
        headerCenter.setBorder(new EmptyBorder(6, 0, 6, 0));
        header.setDefaultRenderer(headerCenter);

        DefaultTableCellRenderer centerRender = new DefaultTableCellRenderer();
        centerRender.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Object.class, centerRender);

        DefaultTableCellRenderer leftRender = new DefaultTableCellRenderer();
        leftRender.setHorizontalAlignment(SwingConstants.LEFT);
        table.getColumnModel().getColumn(1).setCellRenderer(leftRender);

        table.setSelectionBackground(new Color(204, 227, 255));
        table.setSelectionForeground(Color.BLACK);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);
    }

    private void styleButton(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 14, 8, 14));
    }
}

