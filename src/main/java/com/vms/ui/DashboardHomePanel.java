package com.vms.ui;

import com.vms.model.Visitor;
import com.vms.service.VisitorService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * DashboardHomePanel - Main overview panel displaying real-time statistics and recent activity.
 */
public class DashboardHomePanel extends JPanel {

    private final VisitorService visitorService;
    private JLabel totalVisitorsVal, todayVisitorsVal, currentVisitorsVal, pendingVal;
    private JTable recentTable;
    private DefaultTableModel tableModel;

    public DashboardHomePanel() {
        this.visitorService = new VisitorService();
        initializeUI();
        refreshData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(20, 20));
        setBackground(UIConstants.BG_MAIN);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top Metrics Cards Container
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setOpaque(false);

        statsPanel.add(createStatCard("Total Visitors", "0", UIConstants.PRIMARY, "Total registered in system"));
        statsPanel.add(createStatCard("Today's Visits", "0", UIConstants.ACCENT, "Registered / Visited today"));
        statsPanel.add(createStatCard("Currently Inside", "0", UIConstants.SUCCESS, "Visitors in facility now"));
        statsPanel.add(createStatCard("Pending Approval", "0", UIConstants.WARNING, "Awaiting receptionist review"));

        add(statsPanel, BorderLayout.NORTH);

        // Center Content - Recent Visitors Table
        JPanel tableContainer = new JPanel(new BorderLayout(0, 10));
        tableContainer.setBackground(Color.WHITE);
        tableContainer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Table Header Panel
        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setOpaque(false);
        JLabel tableTitle = new JLabel("Recent Visitor Activity");
        tableTitle.setFont(UIConstants.FONT_TITLE);
        tableTitle.setForeground(UIConstants.TEXT_PRIMARY);

        JButton refreshBtn = UIConstants.createSecondaryButton("Refresh");
        refreshBtn.setPreferredSize(new Dimension(90, 32));
        refreshBtn.addActionListener(e -> refreshData());

        tableHeader.add(tableTitle, BorderLayout.WEST);
        tableHeader.add(refreshBtn, BorderLayout.EAST);
        tableContainer.add(tableHeader, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Name", "Contact", "Purpose", "Host Person", "Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        recentTable = new JTable(tableModel);
        recentTable.setFont(UIConstants.FONT_BODY);
        recentTable.setRowHeight(35);
        recentTable.setSelectionBackground(UIConstants.PRIMARY_LIGHT);
        recentTable.setSelectionForeground(UIConstants.TEXT_PRIMARY);
        recentTable.getTableHeader().setFont(UIConstants.FONT_BODY_BOLD);
        recentTable.getTableHeader().setBackground(new Color(240, 243, 246));
        recentTable.getTableHeader().setForeground(UIConstants.TEXT_PRIMARY);

        // Custom status column renderer
        recentTable.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel c = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setHorizontalAlignment(SwingConstants.CENTER);
                String status = (String) value;
                if ("Checked In".equalsIgnoreCase(status)) {
                    c.setForeground(UIConstants.SUCCESS);
                    c.setText("● Checked In");
                } else if ("Checked Out".equalsIgnoreCase(status)) {
                    c.setForeground(UIConstants.TEXT_SECONDARY);
                    c.setText("✓ Checked Out");
                } else if ("Approved".equalsIgnoreCase(status)) {
                    c.setForeground(UIConstants.ACCENT);
                    c.setText("✓ Approved");
                } else if ("Pending".equalsIgnoreCase(status)) {
                    c.setForeground(UIConstants.WARNING);
                    c.setText("⏳ Pending");
                } else if ("Rejected".equalsIgnoreCase(status)) {
                    c.setForeground(UIConstants.DANGER);
                    c.setText("✕ Rejected");
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(recentTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tableContainer.add(scrollPane, BorderLayout.CENTER);

        add(tableContainer, BorderLayout.CENTER);
    }

    private JPanel createStatCard(String title, String initialVal, Color accentColor, String subtitle) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Color accent line on top
        JPanel topBar = new JPanel();
        topBar.setBackground(accentColor);
        topBar.setPreferredSize(new Dimension(10, 4));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(UIConstants.FONT_BODY_BOLD);
        titleLbl.setForeground(UIConstants.TEXT_SECONDARY);

        JLabel valLbl = new JLabel(initialVal);
        valLbl.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valLbl.setForeground(UIConstants.TEXT_PRIMARY);

        // Save reference for updating
        if (title.contains("Total")) totalVisitorsVal = valLbl;
        else if (title.contains("Today")) todayVisitorsVal = valLbl;
        else if (title.contains("Inside")) currentVisitorsVal = valLbl;
        else if (title.contains("Pending")) pendingVal = valLbl;

        JLabel subLbl = new JLabel(subtitle);
        subLbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        subLbl.setForeground(new Color(140, 150, 160));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);
        content.add(titleLbl);
        content.add(Box.createVerticalStrut(5));
        content.add(valLbl);
        content.add(Box.createVerticalStrut(3));
        content.add(subLbl);

        card.add(topBar, BorderLayout.NORTH);
        card.add(content, BorderLayout.CENTER);

        return card;
    }

    public void refreshData() {
        if (totalVisitorsVal != null) totalVisitorsVal.setText(String.valueOf(visitorService.getTotalVisitors()));
        if (todayVisitorsVal != null) todayVisitorsVal.setText(String.valueOf(visitorService.getTodayVisitors()));
        if (currentVisitorsVal != null) currentVisitorsVal.setText(String.valueOf(visitorService.getCurrentVisitorCount()));
        if (pendingVal != null) pendingVal.setText(String.valueOf(visitorService.getPendingVisitors()));

        // Populate recent activity
        tableModel.setRowCount(0);
        List<Visitor> visitors = visitorService.getAllVisitors();
        int limit = Math.min(15, visitors.size());
        for (int i = 0; i < limit; i++) {
            Visitor v = visitors.get(i);
            tableModel.addRow(new Object[]{
                v.getVisitorId(),
                v.getFullName(),
                v.getContact(),
                v.getPurpose(),
                v.getPersonToMeet(),
                v.getVisitDate(),
                v.getStatus()
            });
        }
    }
}
