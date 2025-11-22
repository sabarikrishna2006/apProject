package edu.univ.erp.ui.Instructor;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class StatisticsPanel extends JPanel {

    private JComboBox<String> sectionCombo;

    public StatisticsPanel() {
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

        JLabel title = new JLabel("Class Statistics");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        title.setForeground(new Color(60, 60, 60));
        topPanel.add(title, BorderLayout.WEST);

        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        controlsPanel.setOpaque(false);

        JLabel sectionLabel = new JLabel("Section:");
        sectionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sectionCombo = new JComboBox<>(new String[]{"CSE101 - A1", "CSE205 - B1", "CSE301 - A2"});
        sectionCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sectionCombo.addActionListener(e -> loadStatistics());

        controlsPanel.add(sectionLabel);
        controlsPanel.add(sectionCombo);

        topPanel.add(controlsPanel, BorderLayout.CENTER);
        card.add(topPanel, BorderLayout.NORTH);

        // Statistics cards
        JPanel statsCardsPanel = new JPanel(new GridLayout(2, 2, 16, 16));
        statsCardsPanel.setOpaque(false);
        statsCardsPanel.setBorder(new EmptyBorder(0, 0, 16, 0));

        statsCardsPanel.add(createStatCard("Average Score", "85.6", new Color(230, 242, 255)));
        statsCardsPanel.add(createStatCard("Highest Score", "98.0", new Color(236, 251, 243)));
        statsCardsPanel.add(createStatCard("Lowest Score", "62.0", new Color(255, 244, 231)));
        statsCardsPanel.add(createStatCard("Pass Rate", "92%", new Color(242, 239, 255)));

        card.add(statsCardsPanel, BorderLayout.CENTER);

        // Grade distribution table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setOpaque(false);
        tablePanel.setBorder(new EmptyBorder(16, 0, 0, 0));

        JLabel tableTitle = new JLabel("Grade Distribution");
        tableTitle.setFont(new Font("Segoe UI Semibold", Font.BOLD, 14));
        tableTitle.setForeground(new Color(60, 60, 60));
        tableTitle.setBorder(new EmptyBorder(0, 0, 8, 0));
        tablePanel.add(tableTitle, BorderLayout.NORTH);

        String[] cols = {"Grade Range", "Count", "Percentage"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        model.addRow(new Object[]{"90-100 (A)", "12", "24%"});
        model.addRow(new Object[]{"80-89 (B)", "18", "36%"});
        model.addRow(new Object[]{"70-79 (C)", "15", "30%"});
        model.addRow(new Object[]{"60-69 (D)", "4", "8%"});
        model.addRow(new Object[]{"Below 60 (F)", "1", "2%"});

        JTable table = new JTable(model);
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(248, 252, 255));
        tablePanel.add(scroll, BorderLayout.CENTER);

        card.add(tablePanel, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    private JPanel createStatCard(String label, String value, Color bg) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(bg);
        card.setBorder(new EmptyBorder(16, 18, 16, 18));

        JLabel valueLbl = new JLabel(value);
        valueLbl.setFont(new Font("Segoe UI Semibold", Font.BOLD, 24));
        valueLbl.setForeground(new Color(0, 90, 180));

        JLabel textLbl = new JLabel(label);
        textLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        textLbl.setForeground(new Color(90, 90, 90));

        card.add(valueLbl, BorderLayout.NORTH);
        card.add(textLbl, BorderLayout.SOUTH);

        return card;
    }

    private void loadStatistics() {
        // TODO: Load statistics from backend based on selected section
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

        table.setSelectionBackground(new Color(204, 227, 255));
        table.setSelectionForeground(Color.BLACK);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);
    }
}

