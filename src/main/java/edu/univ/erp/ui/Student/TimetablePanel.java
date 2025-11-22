package edu.univ.erp.ui.Student;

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
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel title = new JLabel("Weekly Timetable");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));
        title.setBorder(new EmptyBorder(0, 0, 4, 0));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(title, BorderLayout.WEST);
        titlePanel.setBorder(new EmptyBorder(0, 0, 16, 0));
        card.add(titlePanel, BorderLayout.NORTH);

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
        scroll.setViewportBorder(new EmptyBorder(4, 4, 4, 4));
        scroll.getViewport().setBackground(new Color(248, 252, 255));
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
        table.setRowHeight(36);

        // Light-blue table background
        table.setBackground(new Color(248, 252, 255));
        table.setGridColor(new Color(230, 230, 230));
        table.setShowVerticalLines(false);

        // Header style
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));
        header.setBackground(new Color(230, 242, 255));
        header.setForeground(new Color(30, 30, 30));
        header.setOpaque(true);

        // Center header text
        DefaultTableCellRenderer headerCenter = new DefaultTableCellRenderer();
        headerCenter.setHorizontalAlignment(SwingConstants.CENTER);
        headerCenter.setBorder(new EmptyBorder(10, 12, 10, 12));
        header.setDefaultRenderer(headerCenter);

        // Center-align all cells
        DefaultTableCellRenderer centerRender = new DefaultTableCellRenderer();
        centerRender.setHorizontalAlignment(SwingConstants.CENTER);
        centerRender.setBorder(new EmptyBorder(0, 12, 0, 12));
        table.setDefaultRenderer(Object.class, centerRender);
        
        // Left-align Course column (index 2) for better readability
        DefaultTableCellRenderer leftRender = new DefaultTableCellRenderer();
        leftRender.setHorizontalAlignment(SwingConstants.LEFT);
        leftRender.setBorder(new EmptyBorder(0, 12, 0, 12));
        table.getColumnModel().getColumn(2).setCellRenderer(leftRender);

        // Selection styling
        table.setSelectionBackground(new Color(204, 227, 255));
        table.setSelectionForeground(Color.BLACK);
    }
}
