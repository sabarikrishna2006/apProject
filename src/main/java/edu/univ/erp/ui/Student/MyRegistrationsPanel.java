package edu.univ.erp.ui.Student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class MyRegistrationsPanel extends JPanel {

    public MyRegistrationsPanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(0, 20, 20, 20));

        // MAIN CARD
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        // TITLE
        JLabel title = new JLabel("My Registrations");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));
        title.setBorder(new EmptyBorder(0, 0, 4, 0));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(title, BorderLayout.WEST);
        titlePanel.setBorder(new EmptyBorder(0, 0, 16, 0));
        card.add(titlePanel, BorderLayout.NORTH);

        // TABLE MODEL
        String[] cols = {"Course", "Section", "Instructor", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        model.addRow(new Object[]{"CSE101 - Intro to Programming", "A1", "Dr. Sharma", "Registered"});
        model.addRow(new Object[]{"MTH102 - Calculus II", "B2", "Dr. Gupta", "Registered"});
        model.addRow(new Object[]{"HSS201 - Psychology", "C1", "Dr. Rao", "Waitlisted"});

        JTable table = new JTable(model);

        // --- APPLY NEW STYLING ---
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setViewportBorder(new EmptyBorder(4, 4, 4, 4));
        scroll.getViewport().setBackground(new Color(248, 252, 255));
        card.add(scroll, BorderLayout.CENTER);

        // ==============================
        // DROP BUTTON
        // ==============================
        JButton dropBtn = new JButton("Drop Selected Section");
        dropBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        dropBtn.setBackground(new Color(217, 83, 79));   // modern red
        dropBtn.setForeground(Color.WHITE);
        dropBtn.setFocusPainted(false);
        dropBtn.setBorder(new EmptyBorder(8, 14, 8, 14));
        dropBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        dropBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select a registration to drop.",
                        "No selection",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            String course = table.getValueAt(row, 0).toString();
            int c = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to drop:\n" + course + " ?",
                    "Confirm drop",
                    JOptionPane.YES_NO_OPTION
            );
            if (c == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(
                        this,
                        "Drop request submitted for:\n" + course +
                                "\n\n(TODO: enforce deadline & update DB)",
                        "Drop Section",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomRow.setOpaque(false);
        bottomRow.add(dropBtn);
        bottomRow.setBorder(new EmptyBorder(16, 0, 0, 0));

        card.add(bottomRow, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    // ==================================================================
    // TABLE STYLING (same as Course Catalog)
    // ==================================================================
    private void styleTable(JTable table) {

        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(36);
        table.setBackground(new Color(248, 252, 255));
        table.setGridColor(new Color(230, 230, 230));
        table.setShowVerticalLines(false);

        // ----- HEADER -----
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));
        header.setBackground(new Color(230, 242, 255));
        header.setForeground(new Color(30, 30, 30));
        header.setOpaque(true);

        DefaultTableCellRenderer headerCenter = new DefaultTableCellRenderer();
        headerCenter.setHorizontalAlignment(SwingConstants.CENTER);
        headerCenter.setBorder(new EmptyBorder(10, 12, 10, 12));
        header.setDefaultRenderer(headerCenter);

        // ----- CELL ALIGNMENT -----
        DefaultTableCellRenderer centerRender = new DefaultTableCellRenderer();
        centerRender.setHorizontalAlignment(SwingConstants.CENTER);
        centerRender.setBorder(new EmptyBorder(0, 12, 0, 12));
        table.setDefaultRenderer(Object.class, centerRender);

        // ----- SELECTION STYLING -----
        table.setSelectionBackground(new Color(204, 227, 255));
        table.setSelectionForeground(Color.BLACK);
    }
}
