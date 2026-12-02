package com.vms.ui;

import com.vms.model.Visitor;
import com.vms.service.VisitorService;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.List;

/**
 * VisitorHistoryPanel - Full logs of visitor records with advanced search, status filtering, and CSV export.
 */
public class VisitorHistoryPanel extends JPanel {

    private final VisitorService visitorService;
    private JTable historyTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> statusFilterCombo;
    private JLabel totalRecordsLabel;
    private List<Visitor> currentDisplayedList;

    public VisitorHistoryPanel() {
        this.visitorService = new VisitorService();
        initializeUI();
        refreshData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(15, 15));
        setBackground(UIConstants.BG_MAIN);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top Control Header
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setOpaque(false);

        // Header Titles
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel titleLbl = new JLabel("Visitor History & Logs");
        titleLbl.setFont(UIConstants.FONT_TITLE);
        titleLbl.setForeground(UIConstants.TEXT_PRIMARY);

        totalRecordsLabel = new JLabel("Showing 0 records");
        totalRecordsLabel.setFont(UIConstants.FONT_BODY);
        totalRecordsLabel.setForeground(UIConstants.TEXT_SECONDARY);

        titlePanel.add(titleLbl);
        titlePanel.add(Box.createVerticalStrut(3));
        titlePanel.add(totalRecordsLabel);

        // Filters Panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        filterPanel.setOpaque(false);

        searchField = new JTextField(12);
        searchField.setFont(UIConstants.FONT_BODY);
        searchField.setToolTipText("Search ID, Name, Host...");

        String[] statuses = {"All Statuses", "Pending", "Approved", "Checked In", "Checked Out", "Rejected"};
        statusFilterCombo = new JComboBox<>(statuses);
        statusFilterCombo.setFont(UIConstants.FONT_BODY);
        statusFilterCombo.addActionListener(e -> applyFilter());

        JButton searchBtn = UIConstants.createPrimaryButton("Filter");
        searchBtn.setPreferredSize(new Dimension(85, 32));
        searchBtn.addActionListener(e -> applyFilter());

        JButton viewDetailBtn = UIConstants.createSecondaryButton("View Details");
        viewDetailBtn.setPreferredSize(new Dimension(110, 32));
        viewDetailBtn.addActionListener(e -> handleViewDetails());

        JButton exportBtn = UIConstants.createPrimaryButton("Export CSV");
        exportBtn.setBackground(UIConstants.SUCCESS);
        exportBtn.setPreferredSize(new Dimension(110, 32));
        exportBtn.addActionListener(e -> handleExportCSV());

        JButton refreshBtn = UIConstants.createSecondaryButton("Refresh");
        refreshBtn.setPreferredSize(new Dimension(90, 32));
        refreshBtn.addActionListener(e -> refreshData());

        filterPanel.add(new JLabel("Search:"));
        filterPanel.add(searchField);
        filterPanel.add(new JLabel("Status:"));
        filterPanel.add(statusFilterCombo);
        filterPanel.add(searchBtn);
        filterPanel.add(viewDetailBtn);
        filterPanel.add(exportBtn);
        filterPanel.add(refreshBtn);

        topPanel.add(titlePanel, BorderLayout.WEST);
        topPanel.add(filterPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Center Table Card
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        String[] columns = {"Visitor ID", "Full Name", "Contact", "Purpose", "Host Person", "Visit Date", "In Time", "Out Time", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(tableModel);
        historyTable.setFont(UIConstants.FONT_BODY);
        historyTable.setRowHeight(34);
        historyTable.setSelectionBackground(UIConstants.PRIMARY_LIGHT);
        historyTable.setSelectionForeground(UIConstants.TEXT_PRIMARY);
        historyTable.getTableHeader().setFont(UIConstants.FONT_BODY_BOLD);
        historyTable.getTableHeader().setBackground(new Color(240, 243, 246));
        historyTable.getTableHeader().setForeground(UIConstants.TEXT_PRIMARY);

        // Status Renderer
        historyTable.getColumnModel().getColumn(8).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel c = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setHorizontalAlignment(SwingConstants.CENTER);
                String st = (String) value;
                if ("Checked In".equalsIgnoreCase(st)) {
                    c.setForeground(UIConstants.SUCCESS);
                } else if ("Checked Out".equalsIgnoreCase(st)) {
                    c.setForeground(UIConstants.TEXT_SECONDARY);
                } else if ("Pending".equalsIgnoreCase(st)) {
                    c.setForeground(UIConstants.WARNING);
                } else if ("Approved".equalsIgnoreCase(st)) {
                    c.setForeground(UIConstants.ACCENT);
                } else if ("Rejected".equalsIgnoreCase(st)) {
                    c.setForeground(UIConstants.DANGER);
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(historyTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tableCard.add(scrollPane, BorderLayout.CENTER);

        add(tableCard, BorderLayout.CENTER);
    }

    public void refreshData() {
        searchField.setText("");
        statusFilterCombo.setSelectedIndex(0);
        currentDisplayedList = visitorService.getAllVisitors();
        updateTable(currentDisplayedList);
    }

    private void applyFilter() {
        String keyword = searchField.getText().trim();
        String selectedStatus = (String) statusFilterCombo.getSelectedItem();

        List<Visitor> list = visitorService.getAllVisitors();
        if (!keyword.isEmpty()) {
            list = visitorService.searchVisitors(keyword);
        }

        if (selectedStatus != null && !"All Statuses".equalsIgnoreCase(selectedStatus)) {
            list = list.stream()
                .filter(v -> selectedStatus.equalsIgnoreCase(v.getStatus()))
                .toList();
        }

        currentDisplayedList = list;
        updateTable(list);
    }

    private void updateTable(List<Visitor> list) {
        tableModel.setRowCount(0);
        for (Visitor v : list) {
            tableModel.addRow(new Object[]{
                v.getVisitorId(),
                v.getFullName(),
                v.getContact(),
                v.getPurpose(),
                v.getPersonToMeet(),
                v.getVisitDate(),
                v.getCheckInTime() != null ? v.getCheckInTime() : "-",
                v.getCheckOutTime() != null ? v.getCheckOutTime() : "-",
                v.getStatus()
            });
        }
        totalRecordsLabel.setText("Showing " + list.size() + " record(s)");
    }

    private void handleViewDetails() {
        int row = historyTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a visitor to view details.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String visitorId = (String) tableModel.getValueAt(row, 0);
        Visitor visitor = visitorService.getVisitor(visitorId);
        if (visitor == null) {
            JOptionPane.showMessageDialog(this, "Visitor details could not be found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Visitor Details - " + visitorId, true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(450, 480);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(10, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);

        addDetailRow(panel, "Visitor ID:", visitor.getVisitorId());
        addDetailRow(panel, "Full Name:", visitor.getFullName());
        addDetailRow(panel, "Contact Phone:", visitor.getContact());
        addDetailRow(panel, "Email Address:", visitor.getEmail() != null ? visitor.getEmail() : "N/A");
        addDetailRow(panel, "Home Address:", visitor.getAddress() != null ? visitor.getAddress() : "N/A");
        addDetailRow(panel, "Purpose of Visit:", visitor.getPurpose());
        addDetailRow(panel, "Person to Meet:", visitor.getPersonToMeet());
        addDetailRow(panel, "Visit Date:", visitor.getVisitDate());
        addDetailRow(panel, "Check-In Time:", visitor.getCheckInTime() != null ? visitor.getCheckInTime() : "Not Checked In");
        addDetailRow(panel, "Check-Out Time:", visitor.getCheckOutTime() != null ? visitor.getCheckOutTime() : "Not Checked Out");

        JButton closeBtn = UIConstants.createPrimaryButton("Close");
        closeBtn.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(UIConstants.BG_MAIN);
        btnPanel.add(closeBtn);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void addDetailRow(JPanel panel, String label, String value) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(UIConstants.FONT_BODY_BOLD);
        JLabel val = new JLabel(value);
        val.setFont(UIConstants.FONT_BODY);
        panel.add(lbl);
        panel.add(val);
    }

    private void handleExportCSV() {
        if (currentDisplayedList == null || currentDisplayedList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No data available to export.", "Empty Export", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Visitor History CSV");
        fileChooser.setFileFilter(new FileNameExtensionFilter("CSV Files (*.csv)", "csv"));
        fileChooser.setSelectedFile(new File("Visitor_History_Report.csv"));

        int choice = fileChooser.showSaveDialog(this);
        if (choice == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            String path = selectedFile.getAbsolutePath();
            if (!path.toLowerCase().endsWith(".csv")) {
                path += ".csv";
            }

            boolean success = visitorService.exportToCSV(currentDisplayedList, path);
            if (success) {
                JOptionPane.showMessageDialog(this, "Successfully exported " + currentDisplayedList.size() + " record(s) to:\n" + path, "Export Complete", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to export CSV file.", "Export Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
