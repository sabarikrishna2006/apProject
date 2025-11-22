package edu.univ.erp.ui.Admin;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class SectionManagementPanel extends JPanel {

    private DefaultTableModel sectionModel;
    private JTable sectionTable;

    public SectionManagementPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(0, 20, 20, 20));

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(16, 18, 18, 18)
        ));

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(new EmptyBorder(0, 0, 12, 0));

        JLabel title = new JLabel("Section Management");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));

        JButton addSectionBtn = new JButton("+ Add Section");
        styleButton(addSectionBtn);
        addSectionBtn.addActionListener(e -> showAddSectionDialog());

        topPanel.add(title, BorderLayout.WEST);
        topPanel.add(addSectionBtn, BorderLayout.EAST);
        card.add(topPanel, BorderLayout.NORTH);

        // Section table
        String[] cols = {"Section ID", "Course", "Instructor", "Schedule", "Room", "Capacity", "Enrolled", "Semester", "Year"};
        sectionModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        // Sample data
        sectionModel.addRow(new Object[]{"SEC001", "CSE101", "Dr. Sharma", "Mon 10–11, Wed 10–11", "LT-101", "60", "28", "Fall", "2024"});
        sectionModel.addRow(new Object[]{"SEC002", "CSE205", "Dr. Verma", "Tue 9–10, Thu 9–10", "LT-205", "60", "32", "Fall", "2024"});
        sectionModel.addRow(new Object[]{"SEC003", "CSE301", "Dr. Gupta", "Mon 2–3, Wed 2–3", "LT-301", "50", "27", "Fall", "2024"});

        sectionTable = new JTable(sectionModel);
        styleTable(sectionTable);

        JScrollPane scroll = new JScrollPane(sectionTable);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(248, 252, 255));
        card.add(scroll, BorderLayout.CENTER);

        // Bottom buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(new EmptyBorder(12, 0, 0, 0));

        JButton assignInstructorBtn = new JButton("Assign Instructor");
        styleButton(assignInstructorBtn);
        assignInstructorBtn.addActionListener(e -> {
            int row = sectionTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a section first.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            showAssignInstructorDialog(row);
        });

        JButton editBtn = new JButton("Edit Section");
        styleButton(editBtn);
        editBtn.addActionListener(e -> {
            int row = sectionTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a section first.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            showEditSectionDialog(row);
        });

        JButton deleteBtn = new JButton("Delete Section");
        styleButton(deleteBtn);
        deleteBtn.setBackground(new Color(220, 53, 69));
        deleteBtn.addActionListener(e -> {
            int row = sectionTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a section first.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String sectionId = sectionTable.getValueAt(row, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete section: " + sectionId + "?\n\nNote: This may affect enrolled students.",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                sectionModel.removeRow(row);
                JOptionPane.showMessageDialog(this, "Section deleted successfully.\n\n(TODO: connect backend)", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        bottomPanel.add(assignInstructorBtn);
        bottomPanel.add(Box.createHorizontalStrut(10));
        bottomPanel.add(editBtn);
        bottomPanel.add(Box.createHorizontalStrut(10));
        bottomPanel.add(deleteBtn);
        card.add(bottomPanel, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    private void showAddSectionDialog() {
        JOptionPane.showMessageDialog(this, "Add section dialog.\n\n(TODO: implement)", "Add Section", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showAssignInstructorDialog(int row) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Assign Instructor", true);
        dialog.setSize(350, 200);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Section:"), gbc);
        gbc.gridx = 1;
        JLabel sectionLabel = new JLabel(sectionTable.getValueAt(row, 0).toString());
        panel.add(sectionLabel, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Instructor:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> instructorCombo = new JComboBox<>(new String[]{"Dr. Sharma", "Dr. Verma", "Dr. Gupta", "Dr. Rao"});
        panel.add(instructorCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton saveBtn = new JButton("Assign");
        styleButton(saveBtn);
        saveBtn.addActionListener(e -> {
            sectionModel.setValueAt(instructorCombo.getSelectedItem(), row, 2);
            JOptionPane.showMessageDialog(dialog, "Instructor assigned successfully!\n\n(TODO: connect backend)", "Success", JOptionPane.INFORMATION_MESSAGE);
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

    private void showEditSectionDialog(int row) {
        JOptionPane.showMessageDialog(this, "Edit section dialog.\n\n(TODO: implement)", "Edit Section", JOptionPane.INFORMATION_MESSAGE);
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
        table.getColumnModel().getColumn(2).setCellRenderer(leftRender);
        table.getColumnModel().getColumn(3).setCellRenderer(leftRender);
        table.getColumnModel().getColumn(4).setCellRenderer(leftRender);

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

