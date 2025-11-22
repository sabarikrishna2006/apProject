package edu.univ.erp.ui.Admin;

import edu.univ.erp.domain.Notification;
import com.formdev.flatlaf.FlatClientProperties;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class NotificationPanel extends JPanel {

    // private final NotificationService service; // Backend removed
    private final List<Notification> localHistory; // Dummy history
    private JTable historyTable;
    private DefaultTableModel tableModel;

    public NotificationPanel() {
        // this.service = new NotificationService();
        this.localHistory = new ArrayList<>();
        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        add(createComposePanel(), BorderLayout.NORTH);
        add(createHistoryPanel(), BorderLayout.CENTER);

        refreshHistory();
    }

    private JPanel createComposePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(20, 20, 20, 20)));

        JLabel titleLbl = new JLabel("Compose Notification");
        titleLbl.setFont(new Font("Segoe UI Semibold", Font.BOLD, 18));
        titleLbl.setForeground(new Color(50, 50, 50));
        panel.add(titleLbl, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(new EmptyBorder(15, 0, 0, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Title Input
        form.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        JTextField titleField = new JTextField();
        titleField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Enter notification title...");
        form.add(titleField, gbc);

        // Recipient Selection
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0;
        form.add(new JLabel("Send To:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        String[] recipients = { "ALL", "STUDENT", "INSTRUCTOR" };
        JComboBox<String> recipientBox = new JComboBox<>(recipients);
        form.add(recipientBox, gbc);

        // Message Input
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        form.add(new JLabel("Message:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        JTextArea messageArea = new JTextArea(4, 30);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Type your message here...");
        JScrollPane scroll = new JScrollPane(messageArea);
        form.add(scroll, gbc);

        // Send Button
        gbc.gridx = 1;
        gbc.gridy++;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        JButton sendBtn = new JButton("Send Notification");
        sendBtn.setBackground(new Color(0, 120, 255));
        sendBtn.setForeground(Color.WHITE);
        sendBtn.setFocusPainted(false);
        sendBtn.setFont(new Font("Segoe UI Semibold", Font.BOLD, 14));

        sendBtn.addActionListener(e -> {
            String title = titleField.getText().trim();
            String message = messageArea.getText().trim();
            String recipient = (String) recipientBox.getSelectedItem();

            if (title.isEmpty() || message.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title and Message cannot be empty.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Mock sending
            Notification n = new Notification(localHistory.size() + 1, title, message, recipient,
                    new Timestamp(System.currentTimeMillis()), "Admin");
            localHistory.add(0, n); // Add to top

            JOptionPane.showMessageDialog(this, "Notification sent successfully! (Mock)");
            titleField.setText("");
            messageArea.setText("");
            refreshHistory();
        });

        form.add(sendBtn, gbc);
        panel.add(form, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 0, 0, 0));

        JLabel titleLbl = new JLabel("Sent History");
        titleLbl.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        titleLbl.setForeground(new Color(60, 60, 60));
        titleLbl.setBorder(new EmptyBorder(0, 0, 10, 0));
        panel.add(titleLbl, BorderLayout.NORTH);

        String[] cols = { "ID", "Title", "Recipient", "Date" };
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(tableModel);
        styleTable(historyTable);

        JScrollPane scroll = new JScrollPane(historyTable);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
        scroll.getViewport().setBackground(Color.WHITE);

        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private void refreshHistory() {
        tableModel.setRowCount(0);
        // Use local history
        for (Notification n : localHistory) {
            tableModel.addRow(new Object[] {
                    n.getId(),
                    n.getTitle(),
                    n.getRecipientType(),
                    n.getCreatedAt()
            });
        }
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.setRowHeight(30);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(230, 230, 230));

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Object.class, center);
        table.getTableHeader().setDefaultRenderer(center);
    }
}
