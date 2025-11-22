package edu.univ.erp.ui;
import edu.univ.erp.ui.Instructor.MySectionsPanel;
import edu.univ.erp.ui.Instructor.GradebookPanel;
import edu.univ.erp.ui.Instructor.StatisticsPanel;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class InstructorDashboardUI extends JFrame {

    private final String instructorName;

    // Card layout for center content
    private CardLayout cardLayout;
    private JPanel contentPanel;

    // Header title ("Dashboard", "My Sections", ...)
    private JLabel headerTitle;

    // Sidebar buttons (so we can highlight the selected one)
    private JButton dashboardBtn;
    private JButton mySectionsBtn;
    private JButton gradebookBtn;
    private JButton statisticsBtn;

    public InstructorDashboardUI(String instructorName) {
        this.instructorName = instructorName;

        setTitle("Instructor Dashboard - ERP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1150, 650));
        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);
        add(createMainContent(), BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ===========================
    // SIDEBAR (LEFT)
    // ===========================
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setLayout(new BorderLayout());
        sidebar.setBackground(Color.WHITE);
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(230, 230, 230)));

        // Logo / title
        JPanel top = new JPanel();
        top.setBackground(Color.WHITE);
        top.setBorder(new EmptyBorder(20, 20, 20, 20));
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JLabel logoText = new JLabel("University ERP");
        logoText.setFont(new Font("Segoe UI Semibold", Font.BOLD, 18));
        logoText.setForeground(new Color(0, 90, 180));

        JLabel roleText = new JLabel("Instructor Dashboard");
        roleText.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        roleText.setForeground(new Color(130, 130, 130));

        top.add(logoText);
        top.add(Box.createVerticalStrut(4));
        top.add(roleText);

        sidebar.add(top, BorderLayout.NORTH);

        // Nav buttons
        JPanel navPanel = new JPanel();
        navPanel.setBackground(Color.WHITE);
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        dashboardBtn = createSidebarButton("▣  Dashboard", "DASHBOARD", true);
        mySectionsBtn = createSidebarButton("📚  My Sections", "MY_SECTIONS", false);
        gradebookBtn = createSidebarButton("📝  Gradebook", "GRADEBOOK", false);
        statisticsBtn = createSidebarButton("📊  Statistics", "STATISTICS", false);

        navPanel.add(dashboardBtn);
        navPanel.add(mySectionsBtn);
        navPanel.add(gradebookBtn);
        navPanel.add(statisticsBtn);

        sidebar.add(navPanel, BorderLayout.CENTER);

        // Bottom: Logout
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(new EmptyBorder(10, 20, 20, 20));

        JButton logoutBtn = new JButton("Logout");
        styleFlatButton(logoutBtn);
        logoutBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        logoutBtn.setFocusPainted(false);
        logoutBtn.addActionListener(e -> {
            int c = JOptionPane.showConfirmDialog(
                    this,
                    "Do you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );
            if (c == JOptionPane.YES_OPTION) {
                // TODO: go back to LoginUI instead of disposing directly
                dispose();
            }
        });

        bottom.add(logoutBtn, BorderLayout.CENTER);
        sidebar.add(bottom, BorderLayout.SOUTH);
        return sidebar;
    }

    private JButton createSidebarButton(String text, String cardName, boolean selected) {
        JButton btn = new JButton(text);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setMargin(new Insets(8, 14, 8, 10));

        setSidebarSelectedStyle(btn, selected);

        btn.addActionListener(e -> {
            switchCard(cardName);
            updateSidebarSelection(btn);
        });

        return btn;
    }

    private void setSidebarSelectedStyle(JButton btn, boolean selected) {
        if (selected) {
            btn.setBackground(new Color(230, 242, 255));      // light blue
            btn.setForeground(new Color(0, 90, 180));         // main blue
        } else {
            btn.setBackground(Color.WHITE);
            btn.setForeground(new Color(70, 70, 70));
        }
    }

    private void updateSidebarSelection(JButton active) {
        JButton[] all = {dashboardBtn, mySectionsBtn, gradebookBtn, statisticsBtn};
        for (JButton b : all) {
            if (b != null) {
                setSidebarSelectedStyle(b, b == active);
            }
        }
    }

    private void styleFlatButton(JButton btn) {
        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 14, 8, 14));
    }

    // ===========================
    // MAIN CONTENT (RIGHT)
    // ===========================
    private JPanel createMainContent() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(248, 249, 251));

        // Header bar
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(15, 20, 10, 20));

        headerTitle = new JLabel("Dashboard");
        headerTitle.setFont(new Font("Segoe UI Semibold", Font.BOLD, 22));
        headerTitle.setForeground(new Color(50, 50, 50));

        header.add(headerTitle, BorderLayout.WEST);

        // Right side: search + avatar
        JPanel rightHeader = new JPanel();
        rightHeader.setOpaque(false);
        rightHeader.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 0));

        JTextField searchField = new JTextField(18);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(5, 8, 5, 8)
        ));
        searchField.setText("Search sections, students...");
        searchField.setForeground(new Color(160, 160, 160));

        searchField.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (searchField.getText().equals("Search sections, students...")) {
                    searchField.setText("");
                    searchField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Search sections, students...");
                    searchField.setForeground(new Color(160, 160, 160));
                }
            }
        });

        JLabel avatar = new JLabel("👤 " + instructorName);
        avatar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        avatar.setForeground(new Color(80, 80, 80));

        rightHeader.add(searchField);
        rightHeader.add(avatar);
        header.add(rightHeader, BorderLayout.EAST);

        main.add(header, BorderLayout.NORTH);

        // Center: card layout with all pages
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(new Color(248, 249, 251));

        // Add all "pages"
        contentPanel.add(createDashboardPanel(), "DASHBOARD");
        contentPanel.add(new MySectionsPanel(), "MY_SECTIONS");
        contentPanel.add(new GradebookPanel(), "GRADEBOOK");
        contentPanel.add(new StatisticsPanel(), "STATISTICS");

        main.add(contentPanel, BorderLayout.CENTER);
        return main;
    }

    private void switchCard(String cardName) {
        cardLayout.show(contentPanel, cardName);

        // Update title text
        switch (cardName) {
            case "DASHBOARD":
                headerTitle.setText("Dashboard");
                break;
            case "MY_SECTIONS":
                headerTitle.setText("My Sections");
                break;
            case "GRADEBOOK":
                headerTitle.setText("Gradebook");
                break;
            case "STATISTICS":
                headerTitle.setText("Statistics");
                break;
        }
    }

    // ===========================
    // DASHBOARD CONTENT
    // ===========================
    private JPanel createDashboardPanel() {
        JPanel dashboard = new JPanel(new BorderLayout());
        dashboard.setBackground(new Color(248, 249, 251));
        dashboard.setBorder(new EmptyBorder(0, 20, 20, 20));

        dashboard.add(createTopMetricRow(), BorderLayout.NORTH);
        dashboard.add(createBottomContent(), BorderLayout.CENTER);

        return dashboard;
    }

    private JPanel createTopMetricRow() {
        JPanel row = new JPanel(new GridLayout(1, 4, 16, 0));
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(10, 0, 15, 0));

        row.add(createMetricCard("Active Sections", "3", new Color(230, 242, 255)));
        row.add(createMetricCard("Total Students", "87", new Color(236, 251, 243)));
        row.add(createMetricCard("Graded Assessments", "156", new Color(255, 244, 231)));
        row.add(createMetricCard("Avg. Class Score", "78.5", new Color(242, 239, 255)));

        return row;
    }

    private JPanel createMetricCard(String label, String value, Color bg) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(bg);
        card.setBorder(new EmptyBorder(16, 18, 16, 18));

        JLabel valueLbl = new JLabel(value);
        valueLbl.setFont(new Font("Segoe UI Semibold", Font.BOLD, 22));
        valueLbl.setForeground(new Color(0, 90, 180));

        JLabel textLbl = new JLabel(label);
        textLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        textLbl.setForeground(new Color(90, 90, 90));

        card.add(valueLbl, BorderLayout.NORTH);
        card.add(textLbl, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createBottomContent() {
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        bottom.add(createLeftStatsSection(), BorderLayout.CENTER);
        bottom.add(createRightSideColumn(), BorderLayout.EAST);

        return bottom;
    }

    private JPanel createLeftStatsSection() {
        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BorderLayout());
        left.setBorder(new EmptyBorder(0, 0, 0, 16));

        // Current Sections table
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(235, 235, 235)),
                new EmptyBorder(10, 16, 16, 16)
        ));
        tableCard.setPreferredSize(new Dimension(0, 300));

        JLabel tblTitle = new JLabel("My Active Sections");
        tblTitle.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
        tblTitle.setForeground(new Color(60, 60, 60));
        tableCard.add(tblTitle, BorderLayout.NORTH);

        String[] cols = {"Course", "Section", "Students", "Schedule", "Room"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        model.addRow(new Object[]{"CSE101 - Intro to Programming", "A1", "28", "Mon 10–11, Wed 10–11", "LT-101"});
        model.addRow(new Object[]{"CSE205 - Data Structures", "B1", "32", "Tue 9–10, Thu 9–10", "LT-205"});
        model.addRow(new Object[]{"CSE301 - Algorithms", "A2", "27", "Mon 2–3, Wed 2–3", "LT-301"});

        JTable table = new JTable(model);
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(248, 249, 251));
        tableCard.add(scroll, BorderLayout.CENTER);

        left.add(tableCard, BorderLayout.CENTER);

        return left;
    }

    private JPanel createRightSideColumn() {
        JPanel right = new JPanel();
        right.setOpaque(false);
        right.setPreferredSize(new Dimension(260, 0));
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

        // Quick Actions
        JPanel actionsCard = new JPanel();
        actionsCard.setBackground(Color.WHITE);
        actionsCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(235, 235, 235)),
                new EmptyBorder(12, 16, 12, 16)
        ));
        actionsCard.setLayout(new BorderLayout());

        JLabel actionsTitle = new JLabel("Quick Actions");
        actionsTitle.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
        actionsTitle.setForeground(new Color(60, 60, 60));
        actionsCard.add(actionsTitle, BorderLayout.NORTH);

        JPanel actionsList = new JPanel();
        actionsList.setOpaque(false);
        actionsList.setLayout(new BoxLayout(actionsList, BoxLayout.Y_AXIS));
        actionsList.setBorder(new EmptyBorder(8, 0, 0, 0));

        JButton enterGradesBtn = new JButton("Enter Grades");
        styleActionButton(enterGradesBtn);
        JButton viewStatsBtn = new JButton("View Statistics");
        styleActionButton(viewStatsBtn);
        JButton exportCSVBtn = new JButton("Export CSV");
        styleActionButton(exportCSVBtn);

        actionsList.add(enterGradesBtn);
        actionsList.add(Box.createVerticalStrut(8));
        actionsList.add(viewStatsBtn);
        actionsList.add(Box.createVerticalStrut(8));
        actionsList.add(exportCSVBtn);

        actionsCard.add(actionsList, BorderLayout.CENTER);
        right.add(actionsCard);
        right.add(Box.createVerticalStrut(12));

        // Notices
        JPanel noticesCard = new JPanel();
        noticesCard.setBackground(Color.WHITE);
        noticesCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(235, 235, 235)),
                new EmptyBorder(12, 16, 12, 16)
        ));
        noticesCard.setLayout(new BorderLayout());

        JLabel noticeTitle = new JLabel("Notices");
        noticeTitle.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
        noticeTitle.setForeground(new Color(60, 60, 60));
        noticesCard.add(noticeTitle, BorderLayout.NORTH);

        JPanel noticeList = new JPanel();
        noticeList.setOpaque(false);
        noticeList.setLayout(new BoxLayout(noticeList, BoxLayout.Y_AXIS));
        noticeList.setBorder(new EmptyBorder(8, 0, 0, 0));

        noticeList.add(createNoticeItem("Grade submission deadline: Dec 15", "Admin"));
        noticeList.add(createNoticeItem("Mid-sem exam results released", "Academics"));
        noticeList.add(createNoticeItem("New grading policy update", "Admin"));

        JScrollPane noticeScroll = new JScrollPane(noticeList);
        noticeScroll.setBorder(BorderFactory.createEmptyBorder());
        noticeScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        noticesCard.add(noticeScroll, BorderLayout.CENTER);
        right.add(noticesCard);

        return right;
    }

    private void styleActionButton(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 14, 8, 14));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
    }

    private JPanel createNoticeItem(String title, String tag) {
        JPanel item = new JPanel(new BorderLayout());
        item.setBackground(new Color(248, 249, 251));
        item.setBorder(new EmptyBorder(8, 10, 8, 10));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        titleLbl.setForeground(new Color(70, 70, 70));

        JLabel tagLbl = new JLabel(tag);
        tagLbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        tagLbl.setForeground(new Color(0, 90, 180));

        item.add(titleLbl, BorderLayout.CENTER);
        item.add(tagLbl, BorderLayout.SOUTH);

        item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        return item;
    }

    /**
     * Table styling helper used in-dashboard for consistent look
     */
    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        Color lightBlue = new Color(248, 252, 255);
        table.setBackground(lightBlue);
        table.setFillsViewportHeight(true);
        table.setRowHeight(30);
        table.setGridColor(new Color(230, 230, 230));
        table.setShowHorizontalLines(false);
        table.setShowVerticalLines(false);

        table.getTableHeader().setBackground(new Color(230, 242, 255));
        table.getTableHeader().setForeground(new Color(40, 40, 40));
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getTableHeader().setDefaultRenderer(headerRenderer);

        table.setSelectionBackground(new Color(204, 227, 255));
        table.setSelectionForeground(Color.BLACK);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Object.class, center);
    }

    // ===========================
    // MAIN FOR TESTING
    // ===========================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatLightLaf.setup();
            new InstructorDashboardUI("Dr. Sharma");
        });
    }
}

