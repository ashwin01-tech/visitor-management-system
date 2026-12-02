package com.vms.ui;

import com.vms.model.Visitor;
import com.vms.service.VisitorService;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ReportsPanel - Comprehensive visitor statistics, breakdown summaries, and report generation.
 */
public class ReportsPanel extends JPanel {

    private final VisitorService visitorService;
    private JLabel totalVisitsVal, checkedInVal, checkedOutVal, pendingVal, rejectedVal;
    private JTable purposeTable;
    private DefaultTableModel purposeModel;

    public ReportsPanel() {
        this.visitorService = new VisitorService();
        initializeUI();
        refreshData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(20, 20));
        setBackground(UIConstants.BG_MAIN);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel titleLbl = new JLabel("Reports & Visitor Analytics");
        titleLbl.setFont(UIConstants.FONT_TITLE);
        titleLbl.setForeground(UIConstants.TEXT_PRIMARY);

        JLabel subLbl = new JLabel("System statistics overview and category breakdown");
        subLbl.setFont(UIConstants.FONT_BODY);
        subLbl.setForeground(UIConstants.TEXT_SECONDARY);

        titlePanel.add(titleLbl);
        titlePanel.add(Box.createVerticalStrut(3));
        titlePanel.add(subLbl);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionPanel.setOpaque(false);

        JButton exportBtn = UIConstants.createPrimaryButton("Export Full Report (CSV)");
        exportBtn.setBackground(UIConstants.SUCCESS);
        exportBtn.setPreferredSize(new Dimension(190, 34));
        exportBtn.addActionListener(e -> handleExportReport());

        JButton refreshBtn = UIConstants.createSecondaryButton("Refresh");
        refreshBtn.setPreferredSize(new Dimension(90, 34));
        refreshBtn.addActionListener(e -> refreshData());

        actionPanel.add(exportBtn);
        actionPanel.add(refreshBtn);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(actionPanel, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Center Content Grid
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        centerPanel.setOpaque(false);

        // Left Panel - Status Summary Cards
        JPanel statusSummaryCard = new JPanel(new BorderLayout());
        statusSummaryCard.setBackground(Color.WHITE);
        statusSummaryCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel statusTitle = new JLabel("Status Breakdown Summary");
        statusTitle.setFont(UIConstants.FONT_BODY_BOLD);
        statusTitle.setForeground(UIConstants.TEXT_PRIMARY);
        statusSummaryCard.add(statusTitle, BorderLayout.NORTH);

        JPanel statusGrid = new JPanel(new GridLayout(5, 2, 10, 15));
        statusGrid.setOpaque(false);
        statusGrid.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        totalVisitsVal = createMetricRow(statusGrid, "Total Registered Visitors:", UIConstants.PRIMARY);
        checkedInVal = createMetricRow(statusGrid, "Currently Checked-In:", UIConstants.SUCCESS);
        checkedOutVal = createMetricRow(statusGrid, "Successfully Checked-Out:", UIConstants.TEXT_SECONDARY);
        pendingVal = createMetricRow(statusGrid, "Pending Registrations:", UIConstants.WARNING);
        rejectedVal = createMetricRow(statusGrid, "Rejected Registrations:", UIConstants.DANGER);

        statusSummaryCard.add(statusGrid, BorderLayout.CENTER);

        // Right Panel - Visitor Purpose Distribution Table
        JPanel purposeCard = new JPanel(new BorderLayout(0, 10));
        purposeCard.setBackground(Color.WHITE);
        purposeCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel purposeTitle = new JLabel("Visits Breakdown by Purpose");
        purposeTitle.setFont(UIConstants.FONT_BODY_BOLD);
        purposeTitle.setForeground(UIConstants.TEXT_PRIMARY);
        purposeCard.add(purposeTitle, BorderLayout.NORTH);

        String[] cols = {"Visit Purpose", "Visitor Count", "Percentage"};
        purposeModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        purposeTable = new JTable(purposeModel);
        purposeTable.setFont(UIConstants.FONT_BODY);
        purposeTable.setRowHeight(32);
        purposeTable.getTableHeader().setFont(UIConstants.FONT_BODY_BOLD);
        purposeTable.getTableHeader().setBackground(new Color(240, 243, 246));

        JScrollPane scroll = new JScrollPane(purposeTable);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        purposeCard.add(scroll, BorderLayout.CENTER);

        centerPanel.add(statusSummaryCard);
        centerPanel.add(purposeCard);

        add(centerPanel, BorderLayout.CENTER);
    }

    private JLabel createMetricRow(JPanel parent, String labelText, Color color) {
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(UIConstants.FONT_BODY_BOLD);
        lbl.setForeground(UIConstants.TEXT_PRIMARY);

        JLabel val = new JLabel("0");
        val.setFont(new Font("Segoe UI", Font.BOLD, 18));
        val.setForeground(color);

        parent.add(lbl);
        parent.add(val);
        return val;
    }

    public void refreshData() {
        List<Visitor> visitors = visitorService.getAllVisitors();
        int total = visitors.size();
        int checkedIn = 0;
        int checkedOut = 0;
        int pending = 0;
        int rejected = 0;

        Map<String, Integer> purposeCounts = new HashMap<>();

        for (Visitor v : visitors) {
            String st = v.getStatus() != null ? v.getStatus() : "";
            if ("Checked In".equalsIgnoreCase(st)) checkedIn++;
            else if ("Checked Out".equalsIgnoreCase(st)) checkedOut++;
            else if ("Pending".equalsIgnoreCase(st)) pending++;
            else if ("Rejected".equalsIgnoreCase(st)) rejected++;

            String purpose = v.getPurpose() != null ? v.getPurpose() : "Other";
            purposeCounts.put(purpose, purposeCounts.getOrDefault(purpose, 0) + 1);
        }

        totalVisitsVal.setText(String.valueOf(total));
        checkedInVal.setText(String.valueOf(checkedIn));
        checkedOutVal.setText(String.valueOf(checkedOut));
        pendingVal.setText(String.valueOf(pending));
        rejectedVal.setText(String.valueOf(rejected));

        purposeModel.setRowCount(0);
        for (Map.Entry<String, Integer> entry : purposeCounts.entrySet()) {
            double pct = total > 0 ? ((double) entry.getValue() / total) * 100.0 : 0.0;
            purposeModel.addRow(new Object[]{
                entry.getKey(),
                entry.getValue(),
                String.format("%.1f%%", pct)
            });
        }
    }

    private void handleExportReport() {
        List<Visitor> visitors = visitorService.getAllVisitors();
        if (visitors.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No data available to export.", "Empty Report", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export Full System Report");
        fileChooser.setFileFilter(new FileNameExtensionFilter("CSV Files (*.csv)", "csv"));
        fileChooser.setSelectedFile(new File("Full_Visitor_Management_Report.csv"));

        int choice = fileChooser.showSaveDialog(this);
        if (choice == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            String path = selectedFile.getAbsolutePath();
            if (!path.toLowerCase().endsWith(".csv")) path += ".csv";

            boolean success = visitorService.exportToCSV(visitors, path);
            if (success) {
                JOptionPane.showMessageDialog(this, "Report successfully generated and saved to:\n" + path, "Export Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to generate report file.", "Export Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
