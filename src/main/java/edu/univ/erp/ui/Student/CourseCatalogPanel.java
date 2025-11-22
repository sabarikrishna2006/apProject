package edu.univ.erp.ui.Student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class CourseCatalogPanel extends JPanel {

    public CourseCatalogPanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(0, 20, 20, 20));

        // Outer card
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        // Title (matches MyRegistrations style)
        JLabel title = new JLabel("Course Catalog");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));
        title.setBorder(new EmptyBorder(0, 0, 4, 0));

        // Top row only contains the title (consistent with MyRegistrations panel)
        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        topRow.add(title, BorderLayout.WEST);
        topRow.setBorder(new EmptyBorder(0, 0, 16, 0));

        card.add(topRow, BorderLayout.NORTH);

        // Table
        String[] cols = {"Code", "Title", "Credits", "Capacity", "Instructor", "Schedule"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        // Sample rows
        model.addRow(new Object[]{"CSE101", "Intro to Programming", 4, "60 / 60", "Dr. Sharma", "Mon 10–11, Wed 10–11"});
        model.addRow(new Object[]{"MTH102", "Calculus II", 3, "56 / 60", "Dr. Gupta", "Tue 2–3, Thu 2–3"});
        model.addRow(new Object[]{"HSS201", "Psychology", 3, "40 / 45", "Dr. Rao", "Fri 11–12"});
        model.addRow(new Object[]{"CSE205", "Data Structures", 4, "30 / 60", "Dr. Verma", "Tue 9–10, Thu 9–10"});

        JTable table = new JTable(model);

        // --- Apply Modern Styling ---
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setViewportBorder(new EmptyBorder(4, 4, 4, 4));
        // make viewport background match table background for a seamless look
        scroll.getViewport().setBackground(new Color(248, 252, 255));

        card.add(scroll, BorderLayout.CENTER);

        // Register button
        JButton registerBtn = new JButton("Register for Selected Course");
        registerBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        registerBtn.setBackground(new Color(0, 120, 255));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFocusPainted(false);
        registerBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerBtn.setBorder(new EmptyBorder(8, 14, 8, 14));

        registerBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Please select a course first.",
                        "No Selection",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            String code = table.getValueAt(row, 0).toString();
            String titleStr = table.getValueAt(row, 1).toString();
            JOptionPane.showMessageDialog(
                    this,
                    "Registered for " + code + " - " + titleStr + "\n\n(TODO: connect backend)",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomRow.setOpaque(false);
        bottomRow.setBorder(new EmptyBorder(16, 0, 0, 0));
        bottomRow.add(registerBtn);

        card.add(bottomRow, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    /**
     * Apply modern UI styling to tables to match dashboard.
     */
    private void styleTable(JTable table) {

        // ----- FONT & ROW HEIGHT -----
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(36);

        // ----- TABLE BACKGROUND -----
        table.setBackground(new Color(248, 252, 255));       // light blueish white
        table.setGridColor(new Color(230, 230, 230));
        table.setShowVerticalLines(false);

        // ----- HEADER STYLING -----
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));  // bold but consistent size with other panels
        header.setBackground(new Color(230, 242, 255));               // light blue header (consistent)
        header.setForeground(new Color(30, 30, 30));
        header.setOpaque(true);

        // Center header text
        DefaultTableCellRenderer headerCenter = new DefaultTableCellRenderer();
        headerCenter.setHorizontalAlignment(SwingConstants.CENTER);
        headerCenter.setBorder(new EmptyBorder(10, 12, 10, 12));
        header.setDefaultRenderer(headerCenter);

        // ----- CENTER ALIGN ALL CELLS (except Title column keep left alignment) -----
        DefaultTableCellRenderer centerRender = new DefaultTableCellRenderer();
        centerRender.setHorizontalAlignment(SwingConstants.CENTER);
        centerRender.setBorder(new EmptyBorder(0, 12, 0, 12));
        // Use a custom renderer so that the "Title" column remains left-aligned for readability
        table.setDefaultRenderer(Object.class, centerRender);

        // Make the Title column left-aligned (column index 1)
        DefaultTableCellRenderer leftRender = new DefaultTableCellRenderer();
        leftRender.setHorizontalAlignment(SwingConstants.LEFT);
        leftRender.setBorder(new EmptyBorder(0, 12, 0, 12));
        table.getColumnModel().getColumn(1).setCellRenderer(leftRender);

        // ----- SELECTION COLOR -----
        table.setSelectionBackground(new Color(204, 227, 255));
        table.setSelectionForeground(Color.BLACK);

        // ----- SOME EXTRA VISUAL TIDYING -----
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);
    }
}
