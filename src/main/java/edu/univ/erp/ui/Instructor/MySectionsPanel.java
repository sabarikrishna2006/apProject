package edu.univ.erp.ui.Instructor;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class MySectionsPanel extends JPanel {

    public MySectionsPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(0, 20, 20, 20));

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(16, 18, 18, 18)
        ));

        JLabel title = new JLabel("My Sections");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));
        title.setBorder(new EmptyBorder(0, 0, 8, 0));

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        topRow.add(title, BorderLayout.WEST);
        topRow.setBorder(new EmptyBorder(0, 0, 12, 0));

        card.add(topRow, BorderLayout.NORTH);

        // Table
        String[] cols = {"Course Code", "Course Title", "Section", "Semester", "Year", "Schedule", "Room", "Students"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        // Sample rows
        model.addRow(new Object[]{"CSE101", "Intro to Programming", "A1", "Fall", "2024", "Mon 10–11, Wed 10–11", "LT-101", "28"});
        model.addRow(new Object[]{"CSE205", "Data Structures", "B1", "Fall", "2024", "Tue 9–10, Thu 9–10", "LT-205", "32"});
        model.addRow(new Object[]{"CSE301", "Algorithms", "A2", "Fall", "2024", "Mon 2–3, Wed 2–3", "LT-301", "27"});

        JTable table = new JTable(model);
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(248, 252, 255));

        card.add(scroll, BorderLayout.CENTER);

        // Action buttons
        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomRow.setOpaque(false);
        bottomRow.setBorder(new EmptyBorder(12, 0, 0, 0));

        JButton viewGradebookBtn = new JButton("View Gradebook");
        styleButton(viewGradebookBtn);
        viewGradebookBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Please select a section first.",
                        "No Selection",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            String course = table.getValueAt(row, 0).toString();
            String section = table.getValueAt(row, 2).toString();
            JOptionPane.showMessageDialog(this,
                    "Opening gradebook for " + course + " - " + section + "\n\n(TODO: connect backend)",
                    "Gradebook",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        bottomRow.add(viewGradebookBtn);
        card.add(bottomRow, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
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

