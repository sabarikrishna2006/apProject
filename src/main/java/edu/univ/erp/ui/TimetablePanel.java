package edu.univ.erp.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class TimetablePanel extends JPanel {

    public TimetablePanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(0, 20, 20, 20));

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(235, 235, 235)),
                new EmptyBorder(12, 16, 16, 16)
        ));

        JLabel title = new JLabel("Weekly Timetable");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));
        card.add(title, BorderLayout.NORTH);

        String[] cols = {"Day", "Time", "Course", "Section", "Location"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        model.addRow(new Object[]{"Mon", "10:00–11:00", "CSE101 - Intro to Programming", "A1", "LT-1"});
        model.addRow(new Object[]{"Tue", "14:00–15:00", "MTH102 - Calculus II", "B2", "LT-3"});
        model.addRow(new Object[]{"Wed", "10:00–11:00", "CSE101 - Intro to Programming", "A1", "LT-1"});
        model.addRow(new Object[]{"Fri", "11:00–12:00", "HSS201 - Psychology", "C1", "HSS-2"});

        JTable table = new JTable(model);

        // Apply consistent modern styling
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(248, 249, 251));
        card.add(scroll, BorderLayout.CENTER);

        add(card, BorderLayout.CENTER);
    }

    /**
     * Applies the same table styling used across the dashboard:
     * - light-blue background
     * - bold/darker centered header
     * - centered cells
     * - increased row height for spacing
     */
    private void styleTable(JTable table) {
        // Table font & spacing
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(30);

        // Light-blue table background
        table.setBackground(new Color(248, 252, 255));
        table.setGridColor(new Color(230, 230, 230));
        table.setShowVerticalLines(false);

        // Header style
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI Semibold", Font.BOLD, 14));
        header.setBackground(new Color(220, 235, 255));
        header.setForeground(new Color(30, 30, 30));
        header.setOpaque(true);

        // Center header text
        DefaultTableCellRenderer headerCenter = new DefaultTableCellRenderer();
        headerCenter.setHorizontalAlignment(SwingConstants.CENTER);
        header.setDefaultRenderer(headerCenter);

        // Center-align all cells
        DefaultTableCellRenderer centerRender = new DefaultTableCellRenderer();
        centerRender.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Object.class, centerRender);

        // Selection styling
        table.setSelectionBackground(new Color(204, 227, 255));
        table.setSelectionForeground(Color.BLACK);
    }
}
