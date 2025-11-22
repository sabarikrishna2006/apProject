package edu.univ.erp.ui.Admin;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class CourseManagementPanel extends JPanel {

    private DefaultTableModel courseModel;
    private JTable courseTable;

    public CourseManagementPanel() {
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

        JLabel title = new JLabel("Course Management");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));

        JButton addCourseBtn = new JButton("+ Add Course");
        styleButton(addCourseBtn);
        addCourseBtn.addActionListener(e -> showAddCourseDialog());

        topPanel.add(title, BorderLayout.WEST);
        topPanel.add(addCourseBtn, BorderLayout.EAST);
        card.add(topPanel, BorderLayout.NORTH);

        // Course table
        String[] cols = {"Course Code", "Title", "Credits", "Status"};
        courseModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        // Sample data
        courseModel.addRow(new Object[]{"CSE101", "Intro to Programming", "4", "Active"});
        courseModel.addRow(new Object[]{"CSE205", "Data Structures", "4", "Active"});
        courseModel.addRow(new Object[]{"CSE301", "Algorithms", "3", "Active"});
        courseModel.addRow(new Object[]{"MTH102", "Calculus II", "3", "Active"});
        courseModel.addRow(new Object[]{"HSS201", "Psychology", "3", "Active"});

        courseTable = new JTable(courseModel);
        styleTable(courseTable);

        JScrollPane scroll = new JScrollPane(courseTable);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(248, 252, 255));
        card.add(scroll, BorderLayout.CENTER);

        // Bottom buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(new EmptyBorder(12, 0, 0, 0));

        JButton editBtn = new JButton("Edit Course");
        styleButton(editBtn);
        editBtn.addActionListener(e -> {
            int row = courseTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a course first.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            showEditCourseDialog(row);
        });

        JButton deleteBtn = new JButton("Delete Course");
        styleButton(deleteBtn);
        deleteBtn.setBackground(new Color(220, 53, 69));
        deleteBtn.addActionListener(e -> {
            int row = courseTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a course first.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String code = courseTable.getValueAt(row, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete course: " + code + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                courseModel.removeRow(row);
                JOptionPane.showMessageDialog(this, "Course deleted successfully.\n\n(TODO: connect backend)", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        bottomPanel.add(editBtn);
        bottomPanel.add(Box.createHorizontalStrut(10));
        bottomPanel.add(deleteBtn);
        card.add(bottomPanel, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    private void showAddCourseDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New Course", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Course Code:"), gbc);
        gbc.gridx = 1;
        JTextField codeField = new JTextField(15);
        panel.add(codeField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1;
        JTextField titleField = new JTextField(15);
        panel.add(titleField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Credits:"), gbc);
        gbc.gridx = 1;
        JSpinner creditsSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 6, 1));
        panel.add(creditsSpinner, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton saveBtn = new JButton("Save");
        styleButton(saveBtn);
        saveBtn.addActionListener(e -> {
            // TODO: Validate and save
            courseModel.addRow(new Object[]{codeField.getText(), titleField.getText(), creditsSpinner.getValue().toString(), "Active"});
            JOptionPane.showMessageDialog(dialog, "Course added successfully!\n\n(TODO: connect backend)", "Success", JOptionPane.INFORMATION_MESSAGE);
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

    private void showEditCourseDialog(int row) {
        JOptionPane.showMessageDialog(this, "Edit course functionality.\n\n(TODO: implement)", "Edit Course", JOptionPane.INFORMATION_MESSAGE);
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

