package edu.univ.erp.ui.Student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class GradesPanel extends JPanel {

    public GradesPanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(0, 20, 20, 20));

        // MAIN card
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        // TITLE
        JLabel title = new JLabel("Grades & Transcript");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));
        title.setBorder(new EmptyBorder(0, 0, 4, 0));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(title, BorderLayout.WEST);
        titlePanel.setBorder(new EmptyBorder(0, 0, 16, 0));
        card.add(titlePanel, BorderLayout.NORTH);

        // TABLE MODEL
        String[] cols = {"Course", "Credits", "Quiz", "Midsem", "Endsem", "Grade"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        model.addRow(new Object[]{"CSE101 - Intro to Programming", 4, 18, 24, 46, "A"});
        model.addRow(new Object[]{"MTH102 - Calculus II", 3, 15, 20, 40, "B+"});
        model.addRow(new Object[]{"HSS201 - Psychology", 3, 17, 22, 44, "A-"});

        JTable table = new JTable(model);

        // APPLY MODERN TABLE STYLING
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setViewportBorder(new EmptyBorder(4, 4, 4, 4));
        scroll.getViewport().setBackground(new Color(248, 252, 255));
        card.add(scroll, BorderLayout.CENTER);

        // EXPORT BUTTON
        JButton exportBtn = new JButton("Download Transcript (CSV)");
        exportBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        exportBtn.setBackground(new Color(0, 120, 255));
        exportBtn.setForeground(Color.WHITE);
        exportBtn.setFocusPainted(false);
        exportBtn.setBorder(new EmptyBorder(8, 14, 8, 14));
        exportBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        exportBtn.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Transcript export clicked.\n\n(TODO: generate CSV or PDF from completed courses)",
                "Download Transcript",
                JOptionPane.INFORMATION_MESSAGE
        ));

        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomRow.setOpaque(false);
        bottomRow.add(exportBtn);
        bottomRow.setBorder(new EmptyBorder(16, 0, 0, 0));

        card.add(bottomRow, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    // =====================================================
    // TABLE STYLE (same as Catalog & Registrations)
    // =====================================================
    private void styleTable(JTable table) {

        // Table fonts + spacing
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(36);

        // Light blue background
        table.setBackground(new Color(248, 252, 255));
        table.setGridColor(new Color(230, 230, 230));
        table.setShowVerticalLines(false);

        // Header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));
        header.setOpaque(true);
        header.setBackground(new Color(230, 242, 255));
        header.setForeground(new Color(30, 30, 30));

        // Center-align header text
        DefaultTableCellRenderer headerCenter = new DefaultTableCellRenderer();
        headerCenter.setHorizontalAlignment(SwingConstants.CENTER);
        headerCenter.setBorder(new EmptyBorder(10, 12, 10, 12));
        header.setDefaultRenderer(headerCenter);

        // Center-align all cells
        DefaultTableCellRenderer centerRender = new DefaultTableCellRenderer();
        centerRender.setHorizontalAlignment(SwingConstants.CENTER);
        centerRender.setBorder(new EmptyBorder(0, 12, 0, 12));
        table.setDefaultRenderer(Object.class, centerRender);
        
        // Left-align Course column (index 0) for better readability
        DefaultTableCellRenderer leftRender = new DefaultTableCellRenderer();
        leftRender.setHorizontalAlignment(SwingConstants.LEFT);
        leftRender.setBorder(new EmptyBorder(0, 12, 0, 12));
        table.getColumnModel().getColumn(0).setCellRenderer(leftRender);

        // Selection highlight
        table.setSelectionBackground(new Color(204, 227, 255));
        table.setSelectionForeground(Color.BLACK);
    }
}
