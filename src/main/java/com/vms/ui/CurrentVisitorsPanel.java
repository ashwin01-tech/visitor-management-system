package com.vms.ui;

import com.vms.model.Visitor;
import com.vms.service.VisitorService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * CurrentVisitorsPanel - Displays real-time list of visitors currently inside the facility.
 * Provides instant search and one-click checkout option.
 */
public class CurrentVisitorsPanel extends JPanel {

    private final VisitorService visitorService;
    private JTable visitorsTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JLabel countLabel;

    public CurrentVisitorsPanel() {
        this.visitorService = new VisitorService();
        initializeUI();
        refreshData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(15, 15));
        setBackground(UIConstants.BG_MAIN);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header Section
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel titleLbl = new JLabel("Currently Checked-In Visitors");
        titleLbl.setFont(UIConstants.FONT_TITLE);
        titleLbl.setForeground(UIConstants.TEXT_PRIMARY);

        countLabel = new JLabel("0 visitors currently inside premises");
        countLabel.setFont(UIConstants.FONT_BODY);
        countLabel.setForeground(UIConstants.TEXT_SECONDARY);

        titlePanel.add(titleLbl);
        titlePanel.add(Box.createVerticalStrut(3));
        titlePanel.add(countLabel);

        // Search & Action controls
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionPanel.setOpaque(false);

        searchField = new JTextField(15);
        searchField.setFont(UIConstants.FONT_BODY);
        searchField.setToolTipText("Search by ID or Name...");
        searchField.addActionListener(e -> applyFilter());

        JButton searchBtn = UIConstants.createPrimaryButton("Search");
        searchBtn.setPreferredSize(new Dimension(85, 32));
        searchBtn.addActionListener(e -> applyFilter());

        JButton checkOutSelectedBtn = UIConstants.createDangerButton("Check Out Selected");
        checkOutSelectedBtn.setPreferredSize(new Dimension(150, 32));
        checkOutSelectedBtn.addActionListener(e -> handleCheckOutSelected());

        JButton refreshBtn = UIConstants.createSecondaryButton("Refresh");
        refreshBtn.setPreferredSize(new Dimension(90, 32));
        refreshBtn.addActionListener(e -> refreshData());

        actionPanel.add(new JLabel("Search:"));
        actionPanel.add(searchField);
        actionPanel.add(searchBtn);
        actionPanel.add(checkOutSelectedBtn);
        actionPanel.add(refreshBtn);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(actionPanel, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Center Table Panel
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        String[] columns = {"Visitor ID", "Full Name", "Contact", "Purpose", "Host Person", "Check-In Time", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        visitorsTable = new JTable(tableModel);
        visitorsTable.setFont(UIConstants.FONT_BODY);
        visitorsTable.setRowHeight(36);
        visitorsTable.setSelectionBackground(UIConstants.PRIMARY_LIGHT);
        visitorsTable.setSelectionForeground(UIConstants.TEXT_PRIMARY);
        visitorsTable.getTableHeader().setFont(UIConstants.FONT_BODY_BOLD);
        visitorsTable.getTableHeader().setBackground(new Color(240, 243, 246));
        visitorsTable.getTableHeader().setForeground(UIConstants.TEXT_PRIMARY);

        JScrollPane scrollPane = new JScrollPane(visitorsTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tableCard.add(scrollPane, BorderLayout.CENTER);

        add(tableCard, BorderLayout.CENTER);
    }

    public void refreshData() {
        tableModel.setRowCount(0);
        List<Visitor> currentList = visitorService.getCurrentVisitors();
        for (Visitor v : currentList) {
            tableModel.addRow(new Object[]{
                v.getVisitorId(),
                v.getFullName(),
                v.getContact(),
                v.getPurpose(),
                v.getPersonToMeet(),
                v.getCheckInTime(),
                v.getStatus()
            });
        }
        countLabel.setText(currentList.size() + " visitor(s) currently inside premises");
        searchField.setText("");
    }

    private void applyFilter() {
        String keyword = searchField.getText().trim().toLowerCase();
        if (keyword.isEmpty()) {
            refreshData();
            return;
        }

        tableModel.setRowCount(0);
        List<Visitor> currentList = visitorService.getCurrentVisitors();
        int matchCount = 0;
        for (Visitor v : currentList) {
            if (v.getVisitorId().toLowerCase().contains(keyword) ||
                v.getFullName().toLowerCase().contains(keyword) ||
                v.getPersonToMeet().toLowerCase().contains(keyword)) {
                tableModel.addRow(new Object[]{
                    v.getVisitorId(),
                    v.getFullName(),
                    v.getContact(),
                    v.getPurpose(),
                    v.getPersonToMeet(),
                    v.getCheckInTime(),
                    v.getStatus()
                });
                matchCount++;
            }
        }
        countLabel.setText("Found " + matchCount + " visitor(s) matching filter");
    }

    private void handleCheckOutSelected() {
        int selectedRow = visitorsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a visitor to check out.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String visitorId = (String) tableModel.getValueAt(selectedRow, 0);
        String visitorName = (String) tableModel.getValueAt(selectedRow, 1);

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to check out " + visitorName + " (" + visitorId + ")?",
            "Confirm Check-Out",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            String res = visitorService.checkOutVisitor(visitorId);
            if ("SUCCESS".equals(res)) {
                JOptionPane.showMessageDialog(this, "Visitor " + visitorName + " checked out successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, res, "Check-Out Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
