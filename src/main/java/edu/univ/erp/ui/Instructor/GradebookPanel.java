package edu.univ.erp.ui.Instructor;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class GradebookPanel extends JPanel {

    private JTable gradeTable;
    private DefaultTableModel gradeModel;
    private JComboBox<String> sectionCombo;
    private JComboBox<String> componentCombo;

    public GradebookPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(0, 20, 20, 20));

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(16, 18, 18, 18)
        ));

        // Top controls
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(new EmptyBorder(0, 0, 12, 0));

        JLabel title = new JLabel("Gradebook");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));
        topPanel.add(title, BorderLayout.WEST);

        // Controls panel
        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        controlsPanel.setOpaque(false);

        JLabel sectionLabel = new JLabel("Section:");
        sectionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sectionCombo = new JComboBox<>(new String[]{"CSE101 - A1", "CSE205 - B1", "CSE301 - A2"});
        sectionCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sectionCombo.addActionListener(e -> loadGradebook());

        JLabel componentLabel = new JLabel("Assessment:");
        componentLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        componentCombo = new JComboBox<>(new String[]{"Quiz 1", "Midterm", "End-Sem", "Assignment 1", "Assignment 2"});
        componentCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        componentCombo.addActionListener(e -> loadGradebook());

        controlsPanel.add(sectionLabel);
        controlsPanel.add(sectionCombo);
        controlsPanel.add(Box.createHorizontalStrut(20));
        controlsPanel.add(componentLabel);
        controlsPanel.add(componentCombo);

        topPanel.add(controlsPanel, BorderLayout.CENTER);
        card.add(topPanel, BorderLayout.NORTH);

        // Grade table
        String[] cols = {"Student ID", "Student Name", "Score", "Max Score", "Percentage"};
        gradeModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return col == 2; // Only score is editable
            }
        };

        gradeTable = new JTable(gradeModel);
        styleTable(gradeTable);

        // Make score column editable with validation
        gradeTable.getModel().addTableModelListener(e -> {
            if (e.getColumn() == 2) {
                int row = e.getFirstRow();
                try {
                    String value = gradeTable.getValueAt(row, 2).toString();
                    if (!value.isEmpty()) {
                        Double.parseDouble(value); // Validate it's a number
                        // TODO: Validate against max score
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                            "Please enter a valid number for score.",
                            "Invalid Input",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JScrollPane scroll = new JScrollPane(gradeTable);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(248, 252, 255));
        card.add(scroll, BorderLayout.CENTER);

        // Bottom buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(new EmptyBorder(12, 0, 0, 0));

        JButton saveBtn = new JButton("Save Scores");
        styleButton(saveBtn);
        saveBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Scores saved successfully!\n\n(TODO: connect backend)",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        JButton computeFinalBtn = new JButton("Compute Final Grades");
        styleButton(computeFinalBtn);
        computeFinalBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Final grades computed using weighting rule.\n\n(TODO: connect backend)",
                    "Final Grades",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        bottomPanel.add(saveBtn);
        bottomPanel.add(Box.createHorizontalStrut(10));
        bottomPanel.add(computeFinalBtn);
        card.add(bottomPanel, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);

        // Load initial data
        loadGradebook();
    }

    private void loadGradebook() {
        gradeModel.setRowCount(0);
        // Sample data
        gradeModel.addRow(new Object[]{"STU001", "John Doe", "85", "100", "85.0%"});
        gradeModel.addRow(new Object[]{"STU002", "Jane Smith", "92", "100", "92.0%"});
        gradeModel.addRow(new Object[]{"STU003", "Bob Johnson", "78", "100", "78.0%"});
        gradeModel.addRow(new Object[]{"STU004", "Alice Brown", "88", "100", "88.0%"});
        gradeModel.addRow(new Object[]{"STU005", "Charlie Wilson", "95", "100", "95.0%"});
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

