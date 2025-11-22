package edu.univ.erp.ui;

import edu.univ.erp.ui.Student.CourseCatalogPanel;
import edu.univ.erp.ui.Student.MyRegistrationsPanel;
import edu.univ.erp.ui.Student.TimetablePanel;
import edu.univ.erp.ui.Student.GradesPanel;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class StudentDashboardUI extends JFrame {

    private edu.univ.erp.domain.Student currentStudent;
    private final String studentName;

    // Card layout for center content
    private CardLayout cardLayout;
    private JPanel contentPanel;

    // Header title ("Dashboard", "Course Catalog", ...)
    private JLabel headerTitle;

    // Sidebar buttons (so we can highlight the selected one)
    private JButton dashboardBtn;
    private JButton catalogBtn;
    private JButton registrationsBtn;
    private JButton timetableBtn;
    private JButton gradesBtn;

    public StudentDashboardUI(edu.univ.erp.domain.Student student) {
        this.currentStudent = student;
        this.studentName = student.getFirstName() + " " + student.getLastName();

        setTitle("Student Dashboard - ERP");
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

        JLabel roleText = new JLabel("Student Dashboard");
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
        catalogBtn = createSidebarButton("📚  Course Catalog", "CATALOG", false);
        registrationsBtn = createSidebarButton("📝  My Registrations", "REGISTRATIONS", false);
        timetableBtn = createSidebarButton("🗓  Timetable", "TIMETABLE", false);
        gradesBtn = createSidebarButton("📊  Grades & Transcript", "GRADES", false);

        navPanel.add(dashboardBtn);
        navPanel.add(catalogBtn);
        navPanel.add(registrationsBtn);
        navPanel.add(timetableBtn);
        navPanel.add(gradesBtn);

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
                    JOptionPane.YES_NO_OPTION);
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
            btn.setBackground(new Color(230, 242, 255)); // light blue
            btn.setForeground(new Color(0, 90, 180)); // main blue
        } else {
            btn.setBackground(Color.WHITE);
            btn.setForeground(new Color(70, 70, 70));
        }
    }

    private void updateSidebarSelection(JButton active) {
        JButton[] all = { dashboardBtn, catalogBtn, registrationsBtn, timetableBtn, gradesBtn };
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
                new EmptyBorder(5, 8, 5, 8)));
        searchField.setText("Search courses, sections...");
        searchField.setForeground(new Color(160, 160, 160));

        searchField.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (searchField.getText().equals("Search courses, sections...")) {
                    searchField.setText("");
                    searchField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Search courses, sections...");
                    searchField.setForeground(new Color(160, 160, 160));
                }
            }
        });

        // Avatar / Profile Button
        JButton profileBtn = new JButton(studentName.substring(0, 1));
        profileBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        profileBtn.setForeground(Color.WHITE);
        profileBtn.setBackground(new Color(0, 90, 180));
        profileBtn.setBorderPainted(false);
        profileBtn.setFocusPainted(false);
        profileBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        profileBtn.setPreferredSize(new Dimension(36, 36));

        // Make it circular
        profileBtn.setBorder(new javax.swing.border.Border() {
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                // no border
            }

            public Insets getBorderInsets(Component c) {
                return new Insets(0, 0, 0, 0);
            }

            public boolean isBorderOpaque() {
                return false;
            }
        });

        // Custom painting for circle
        profileBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(c.getBackground());
                g2.fillOval(0, 0, c.getWidth(), c.getHeight());
                super.paint(g2, c);
                g2.dispose();
            }
        });

        // Popup menu
        JPopupMenu profileMenu = new JPopupMenu();
        JMenuItem manageItem = new JMenuItem("Manage Account");
        JMenuItem logoutItem = new JMenuItem("Log Out");

        manageItem.addActionListener(e -> showManageAccountDialog());
        logoutItem.addActionListener(e -> {
            int c = JOptionPane.showConfirmDialog(
                    this,
                    "Do you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION);
            if (c == JOptionPane.YES_OPTION) {
                dispose();
                // In real app, return to login
            }
        });

        profileMenu.add(manageItem);
        profileMenu.addSeparator();
        profileMenu.add(logoutItem);

        profileBtn.addActionListener(e -> {
            profileMenu.show(profileBtn, 0, profileBtn.getHeight());
        });

        rightHeader.add(searchField);
        rightHeader.add(Box.createHorizontalStrut(10));
        rightHeader.add(profileBtn);
        header.add(rightHeader, BorderLayout.EAST);

        main.add(header, BorderLayout.NORTH);

        // Center: card layout with all pages
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(new Color(248, 249, 251));

        // Add all "pages"
        contentPanel.add(createDashboardPanel(), "DASHBOARD");
        contentPanel.add(new CourseCatalogPanel(), "CATALOG");
        contentPanel.add(new MyRegistrationsPanel(), "REGISTRATIONS");
        contentPanel.add(new TimetablePanel(), "TIMETABLE");
        contentPanel.add(new GradesPanel(), "GRADES");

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
            case "CATALOG":
                headerTitle.setText("Course Catalog");
                break;
            case "REGISTRATIONS":
                headerTitle.setText("My Registrations");
                break;
            case "TIMETABLE":
                headerTitle.setText("Timetable");
                break;
            case "GRADES":
                headerTitle.setText("Grades & Transcript");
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

        row.add(createMetricCard("Total Registrations", "3", new Color(230, 242, 255)));
        row.add(createMetricCard("Credits this Semester", "12", new Color(236, 251, 243)));
        row.add(createMetricCard("Completed Courses", "8", new Color(255, 244, 231)));
        row.add(createMetricCard("CGPA (sample)", "8.7", new Color(242, 239, 255)));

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

        // Statistics card
        JPanel statsCard = new JPanel(new BorderLayout());
        statsCard.setBackground(Color.WHITE);
        statsCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(235, 235, 235)),
                new EmptyBorder(14, 16, 14, 16)));
        statsCard.setPreferredSize(new Dimension(0, 260));

        JPanel statsHeader = new JPanel(new BorderLayout());
        statsHeader.setOpaque(false);

        JLabel statsTitle = new JLabel("Statistics");
        statsTitle.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
        statsTitle.setForeground(new Color(60, 60, 60));

        JLabel sortLabel = new JLabel("Sort by  Semester");
        sortLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sortLabel.setForeground(new Color(140, 140, 140));
        sortLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        statsHeader.add(statsTitle, BorderLayout.WEST);
        statsHeader.add(sortLabel, BorderLayout.EAST);
        statsCard.add(statsHeader, BorderLayout.NORTH);

        JPanel chartsRow = new JPanel(new GridLayout(1, 2, 16, 0));
        chartsRow.setOpaque(false);
        chartsRow.add(new CgpaBarChartPanel());
        chartsRow.add(new AttendanceDonutPanel(0.75));

        statsCard.add(chartsRow, BorderLayout.CENTER);
        left.add(statsCard, BorderLayout.CENTER);

        // Current Registrations table
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(235, 235, 235)),
                new EmptyBorder(10, 16, 16, 16)));
        tableCard.setPreferredSize(new Dimension(0, 220));

        JLabel tblTitle = new JLabel("Current Registrations");
        tblTitle.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
        tblTitle.setForeground(new Color(60, 60, 60));
        tableCard.add(tblTitle, BorderLayout.NORTH);

        String[] cols = { "Course", "Section", "Instructor", "Status" };
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        model.addRow(new Object[] { "CSE101 - Intro to Programming", "A1", "Dr. Sharma", "Registered" });
        model.addRow(new Object[] { "MTH102 - Calculus II", "B2", "Dr. Gupta", "Registered" });
        model.addRow(new Object[] { "HSS201 - Psychology", "C1", "Dr. Rao", "Waitlisted" });

        JTable table = new JTable(model);

        // apply consistent styling (center aligned, light blue bg, spacing)
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(248, 249, 251));
        tableCard.add(scroll, BorderLayout.CENTER);

        left.add(tableCard, BorderLayout.SOUTH);

        return left;
    }

    private JPanel createRightSideColumn() {
        JPanel right = new JPanel();
        right.setOpaque(false);
        right.setPreferredSize(new Dimension(260, 0));
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

        // This Week
        JPanel calendarCard = new JPanel();
        calendarCard.setBackground(Color.WHITE);
        calendarCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(235, 235, 235)),
                new EmptyBorder(12, 16, 12, 16)));
        calendarCard.setLayout(new BorderLayout());

        JLabel monthTitle = new JLabel("This Week");
        monthTitle.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
        monthTitle.setForeground(new Color(60, 60, 60));
        calendarCard.add(monthTitle, BorderLayout.NORTH);

        JLabel calendarFake = new JLabel(
                "<html>Mon: CSE101 (10–11)<br/>Wed: MTH102 (2–3)<br/>Fri: HSS201 (11–12)</html>");
        calendarFake.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        calendarFake.setForeground(new Color(90, 90, 90));
        calendarFake.setBorder(new EmptyBorder(8, 0, 4, 0));
        calendarCard.add(calendarFake, BorderLayout.CENTER);

        right.add(calendarCard);
        right.add(Box.createVerticalStrut(12));

        // Notice board
        JPanel noticesCard = new JPanel();
        noticesCard.setBackground(Color.WHITE);
        noticesCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(235, 235, 235)),
                new EmptyBorder(12, 16, 12, 16)));
        noticesCard.setLayout(new BorderLayout());

        JLabel noticeTitle = new JLabel("Notice Board");
        noticeTitle.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
        noticeTitle.setForeground(new Color(60, 60, 60));
        noticesCard.add(noticeTitle, BorderLayout.NORTH);

        JPanel noticeList = new JPanel();
        noticeList.setOpaque(false);
        noticeList.setLayout(new BoxLayout(noticeList, BoxLayout.Y_AXIS));
        noticeList.setBorder(new EmptyBorder(8, 0, 0, 0));

        noticeList.add(createNoticeItem("Mid-sem exam timetable released", "Academics"));
        noticeList.add(createNoticeItem("Project presentation next week", "CSE101"));
        noticeList.add(createNoticeItem("Fee payment deadline approaching", "Admin"));

        JScrollPane noticeScroll = new JScrollPane(noticeList);
        noticeScroll.setBorder(BorderFactory.createEmptyBorder());
        noticeScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        noticesCard.add(noticeScroll, BorderLayout.CENTER);
        right.add(noticesCard);

        return right;
    }

    private JPanel createNoticeItem(String title, String message) {
        JPanel item = new JPanel(new BorderLayout());
        item.setBackground(new Color(248, 249, 251));
        item.setBorder(new EmptyBorder(8, 10, 8, 10));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        titleLbl.setForeground(new Color(70, 70, 70));

        JLabel msgLbl = new JLabel("<html><body style='width: 180px'>" + message + "</body></html>");
        msgLbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        msgLbl.setForeground(new Color(100, 100, 100));

        item.add(titleLbl, BorderLayout.NORTH);
        item.add(msgLbl, BorderLayout.CENTER);

        // item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55)); // Remove fixed
        // height constraint
        return item;
    }

    // ===========================
    // CGPA BAR CHART PANEL
    // ===========================
    private static class CgpaBarChartPanel extends JPanel {

        private final double[] sgpaValues = { 7.2, 7.8, 8.3, 8.7 };
        private final String[] labels = { "Sem 1", "Sem 2", "Sem 3", "Sem 4" };

        public CgpaBarChartPanel() {
            setOpaque(false);
            setPreferredSize(new Dimension(0, 200));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int padding = 25;
            int baseY = h - padding - 15;

            double maxVal = 10.0;
            int barCount = sgpaValues.length;
            int barWidth = (w - 2 * padding) / (barCount * 2);

            g2.setColor(new Color(230, 230, 230));
            g2.drawLine(padding, baseY, w - padding, baseY);

            int x = padding + barWidth / 2;
            for (int i = 0; i < barCount; i++) {
                double v = sgpaValues[i];
                int barHeight = (int) ((v / maxVal) * (h - 3 * padding));
                int y = baseY - barHeight;

                if (i == barCount - 1) {
                    g2.setColor(new Color(0, 120, 255));
                } else {
                    g2.setColor(new Color(102, 178, 255));
                }

                g2.fillRoundRect(x, y, barWidth, barHeight, 10, 10);

                g2.setColor(new Color(80, 80, 80));
                String valueText = String.format("%.1f", v);
                FontMetrics fmVal = g2.getFontMetrics();
                int valueW = fmVal.stringWidth(valueText);
                g2.drawString(valueText, x + (barWidth - valueW) / 2, y - 4);

                g2.setColor(new Color(120, 120, 120));
                String label = labels[i];
                FontMetrics fm = g2.getFontMetrics();
                int labelW = fm.stringWidth(label);
                g2.drawString(label, x + (barWidth - labelW) / 2, baseY + fm.getAscent() + 2);

                x += barWidth * 2;
            }

            g2.dispose();
        }
    }

    // ===========================
    // ATTENDANCE DONUT CHART PANEL
    // ===========================
    private static class AttendanceDonutPanel extends JPanel {

        private final double attendanceFraction;

        public AttendanceDonutPanel(double attendanceFraction) {
            this.attendanceFraction = attendanceFraction;
            setOpaque(false);
            setPreferredSize(new Dimension(0, 200));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int size = Math.min(w, h) - 20;
            int x = (w - size) / 2;
            int y = (h - size) / 2;

            g2.setColor(new Color(225, 235, 255));
            g2.fillOval(x, y, size, size);

            int angle = (int) Math.round(360 * attendanceFraction);
            g2.setColor(new Color(0, 120, 255));
            g2.fillArc(x, y, size, size, 90, -angle);

            int innerSize = (int) (size * 0.55);
            int innerX = x + (size - innerSize) / 2;
            int innerY = y + (size - innerSize) / 2;
            g2.setColor(Color.WHITE);
            g2.fillOval(innerX, innerY, innerSize, innerSize);

            String percentText = (int) Math.round(attendanceFraction * 100) + "%";
            g2.setColor(new Color(40, 40, 40));
            g2.setFont(new Font("Segoe UI Semibold", Font.BOLD, 18));
            FontMetrics fm = g2.getFontMetrics();
            int textW = fm.stringWidth(percentText);
            int textH = fm.getAscent();
            g2.drawString(percentText, w / 2 - textW / 2, h / 2 + textH / 2 - 4);

            g2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            String caption = "Attendance";
            int capW = g2.getFontMetrics().stringWidth(caption);
            g2.setColor(new Color(120, 120, 120));
            g2.drawString(caption, w / 2 - capW / 2, y + size + 18);

            g2.dispose();
        }
    }

    /**
     * Table styling helper used in-dashboard for consistent look:
     * - light-blue background
     * - centered cells + header centered
     * - slightly larger row height
     */
    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        Color lightBlue = new Color(248, 252, 255);
        table.setBackground(lightBlue);
        table.setFillsViewportHeight(true);
        table.setRowHeight(30); // increased spacing
        table.setGridColor(new Color(230, 230, 230));
        table.setShowHorizontalLines(false);
        table.setShowVerticalLines(false);

        // Header background + centered header
        table.getTableHeader().setBackground(new Color(230, 242, 255));
        table.getTableHeader().setForeground(new Color(40, 40, 40));
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getTableHeader().setDefaultRenderer(headerRenderer);

        // Selection colors
        table.setSelectionBackground(new Color(204, 227, 255));
        table.setSelectionForeground(Color.BLACK);

        // Center-align all cell content by default
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Object.class, center);
    }

    private void showManageAccountDialog() {
        JDialog dialog = new JDialog(this, "Manage Account", true);
        dialog.setSize(400, 450);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(new EmptyBorder(20, 20, 20, 20));
        form.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JTextField firstField = new JTextField(currentStudent.getFirstName(), 20);
        JTextField lastField = new JTextField(currentStudent.getLastName(), 20);
        JTextField emailField = new JTextField(currentStudent.getEmail(), 20);

        // Password fields
        JPasswordField oldPassField = new JPasswordField(20);
        JPasswordField newPassField = new JPasswordField(20);

        form.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        form.add(firstField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        form.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 1;
        form.add(lastField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        form.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        form.add(emailField, gbc);

        // Separator for password section
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        form.add(new JSeparator(), gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy++;
        form.add(new JLabel("Old Password:"), gbc);
        gbc.gridx = 1;
        form.add(oldPassField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        form.add(new JLabel("New Password:"), gbc);
        gbc.gridx = 1;
        form.add(newPassField, gbc);

        JPanel btnPanel = new JPanel();
        JButton saveBtn = new JButton("Save Changes");
        styleFlatButton(saveBtn);

        JButton changePassBtn = new JButton("Change Password");
        styleFlatButton(changePassBtn);
        changePassBtn.setBackground(new Color(255, 140, 0)); // Orange for distinction

        saveBtn.addActionListener(e -> {
            // Update object
            String newFirst = firstField.getText().trim();
            String newLast = lastField.getText().trim();
            String newEmail = emailField.getText().trim();

            if (newFirst.isEmpty() || newLast.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Name cannot be empty.");
                return;
            }

            edu.univ.erp.domain.Student updated = new edu.univ.erp.domain.Student(
                    currentStudent.getUserId(),
                    currentStudent.getRollNo(),
                    newFirst,
                    newLast,
                    newEmail,
                    currentStudent.getProgram(),
                    currentStudent.getYear());

            edu.univ.erp.service.StudentService service = new edu.univ.erp.service.StudentService();
            boolean success = service.updateStudent(updated);

            if (success) {
                this.currentStudent = updated;
                JOptionPane.showMessageDialog(dialog, "Profile updated successfully!");
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Failed to update profile.");
            }
        });

        changePassBtn.addActionListener(e -> {
            String oldPass = new String(oldPassField.getPassword());
            String newPass = new String(newPassField.getPassword());

            if (oldPass.isEmpty() || newPass.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please enter both old and new passwords.");
                return;
            }

            edu.univ.erp.service.StudentService service = new edu.univ.erp.service.StudentService();
            boolean success = service.changePassword(currentStudent.getUserId(), oldPass, newPass);

            if (success) {
                JOptionPane.showMessageDialog(dialog, "Password changed successfully!");
                oldPassField.setText("");
                newPassField.setText("");
            } else {
                JOptionPane.showMessageDialog(dialog, "Failed to change password. Check old password.");
            }
        });

        btnPanel.add(saveBtn);
        btnPanel.add(Box.createHorizontalStrut(10));
        btnPanel.add(changePassBtn);

        dialog.add(form, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    // ===========================
    // MAIN FOR TESTING
    // ===========================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatLightLaf.setup();
            // Mock student for testing
            edu.univ.erp.domain.Student mock = new edu.univ.erp.domain.Student(
                    1, "2023001", "Soumil", "Jain", "soumil@example.com", "CSE", 2);
            new StudentDashboardUI(mock);
        });
    }
}
