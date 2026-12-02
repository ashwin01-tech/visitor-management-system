package com.vms.ui;

import com.vms.model.Visitor;
import com.vms.service.VisitorService;

import javax.swing.*;
import java.awt.*;

/**
 * CheckOutFrame - Panel for checking out visitors.
 * 
 * The receptionist enters a Visitor ID, the system displays visitor details,
 * and allows check-out if the visitor is currently checked in.
 */
public class CheckOutFrame extends JPanel {

    private JTextField visitorIdField;
    private JLabel nameValue, contactValue, purposeValue, personValue, statusValue, checkInValue;
    private JButton searchButton, checkOutButton;
    private JPanel detailsCard;
    private final VisitorService visitorService;
    private Visitor currentVisitor;

    public CheckOutFrame() {
        this.visitorService = new VisitorService();
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        setBackground(UIConstants.BG_LIGHT);

        // Header
        JPanel header = createHeader();
        add(header, BorderLayout.NORTH);

        // Content
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(UIConstants.BG_LIGHT);
        content.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Search section
        JPanel searchPanel = createSearchSection();
        content.add(searchPanel);
        content.add(Box.createVerticalStrut(20));

        // Details section
        detailsCard = createDetailsSection();
        detailsCard.setVisible(false);
        content.add(detailsCard);

        add(new JScrollPane(content, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER), BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UIConstants.BG_WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, UIConstants.BORDER_LIGHT),
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        JLabel titleLabel = new JLabel("Check-Out Visitor");
        titleLabel.setFont(UIConstants.FONT_SUBTITLE);
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);

        JLabel subtitleLabel = new JLabel("Search a visitor by their ID to check them out");
        subtitleLabel.setFont(UIConstants.FONT_SMALL);
        subtitleLabel.setForeground(UIConstants.TEXT_SECONDARY);

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setBackground(UIConstants.BG_WHITE);
        textPanel.add(titleLabel, BorderLayout.NORTH);
        textPanel.add(subtitleLabel, BorderLayout.SOUTH);

        header.add(textPanel, BorderLayout.WEST);
        return header;
    }

    private JPanel createSearchSection() {
        JPanel card = UIConstants.createCardPanel();
        card.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        JLabel label = UIConstants.createLabel("Visitor ID:");
        visitorIdField = UIConstants.createStyledTextField();
        visitorIdField.setPreferredSize(new Dimension(200, 35));
        visitorIdField.addActionListener(e -> handleSearch());

        searchButton = UIConstants.createPrimaryButton("Search");
        searchButton.addActionListener(e -> handleSearch());

        card.add(label);
        card.add(visitorIdField);
        card.add(searchButton);

        return card;
    }

    private JPanel createDetailsSection() {
        JPanel card = UIConstants.createCardPanel();
        card.setLayout(new BorderLayout(0, 15));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 380));

        JLabel detailsTitle = UIConstants.createHeadingLabel("Visitor Details");
        card.add(detailsTitle, BorderLayout.NORTH);

        // Details grid
        JPanel grid = new JPanel(new GridBagLayout());
        grid.setBackground(UIConstants.BG_WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 15);
        gbc.anchor = GridBagConstraints.WEST;

        nameValue = createValueLabel();
        contactValue = createValueLabel();
        purposeValue = createValueLabel();
        personValue = createValueLabel();
        checkInValue = createValueLabel();
        statusValue = createValueLabel();

        addDetailRow(grid, gbc, 0, "Full Name:", nameValue);
        addDetailRow(grid, gbc, 1, "Contact:", contactValue);
        addDetailRow(grid, gbc, 2, "Purpose:", purposeValue);
        addDetailRow(grid, gbc, 3, "Person to Meet:", personValue);
        addDetailRow(grid, gbc, 4, "Check-In Time:", checkInValue);
        addDetailRow(grid, gbc, 5, "Status:", statusValue);

        card.add(grid, BorderLayout.CENTER);

        // Action button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonPanel.setBackground(UIConstants.BG_WHITE);

        checkOutButton = UIConstants.createDangerButton("Check-Out");
        checkOutButton.setPreferredSize(new Dimension(150, 40));
        checkOutButton.setBackground(UIConstants.ACCENT_ORANGE);
        checkOutButton.addActionListener(e -> handleCheckOut());

        buttonPanel.add(checkOutButton);
        card.add(buttonPanel, BorderLayout.SOUTH);

        return card;
    }

    private void addDetailRow(JPanel grid, GridBagConstraints gbc, int row, String label, JLabel value) {
        gbc.gridx = 0; gbc.gridy = row;
        JLabel lbl = UIConstants.createLabel(label);
        lbl.setFont(UIConstants.FONT_BODY_BOLD);
        grid.add(lbl, gbc);
        gbc.gridx = 1;
        grid.add(value, gbc);
    }

    private JLabel createValueLabel() {
        JLabel label = new JLabel("-");
        label.setFont(UIConstants.FONT_BODY);
        label.setForeground(UIConstants.TEXT_PRIMARY);
        return label;
    }

    private void handleSearch() {
        String visitorId = visitorIdField.getText().trim().toUpperCase();
        if (visitorId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Visitor ID.", "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        currentVisitor = visitorService.getVisitor(visitorId);
        if (currentVisitor == null) {
            detailsCard.setVisible(false);
            JOptionPane.showMessageDialog(this, "Visitor not found. Please check the Visitor ID.", "Not Found", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Display visitor details
        nameValue.setText(currentVisitor.getFullName());
        contactValue.setText(currentVisitor.getContact());
        purposeValue.setText(currentVisitor.getPurpose());
        personValue.setText(currentVisitor.getPersonToMeet());
        checkInValue.setText(currentVisitor.getCheckInTime() != null ? currentVisitor.getCheckInTime() : "Not checked in");
        statusValue.setText(currentVisitor.getStatus());

        // Color-code status
        switch (currentVisitor.getStatus()) {
            case "Checked-In" -> statusValue.setForeground(UIConstants.ACCENT_GREEN);
            case "Checked-Out" -> statusValue.setForeground(UIConstants.TEXT_SECONDARY);
            case "Pending" -> statusValue.setForeground(UIConstants.ACCENT_ORANGE);
            case "Rejected" -> statusValue.setForeground(UIConstants.ACCENT_RED);
            default -> statusValue.setForeground(UIConstants.TEXT_PRIMARY);
        }

        // Enable check-out only if currently checked in
        checkOutButton.setEnabled(currentVisitor.isCheckedIn());

        detailsCard.setVisible(true);
        revalidate();
        repaint();
    }

    private void handleCheckOut() {
        if (currentVisitor == null) return;

        int confirm = JOptionPane.showConfirmDialog(this,
            "Check out visitor " + currentVisitor.getFullName() + "?",
            "Confirm Check-Out", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        String result = visitorService.checkOutVisitor(currentVisitor.getVisitorId());
        if ("SUCCESS".equals(result)) {
            JOptionPane.showMessageDialog(this,
                "Visitor checked out successfully!\n\n"
                + "Name: " + currentVisitor.getFullName() + "\n"
                + "Visitor ID: " + currentVisitor.getVisitorId(),
                "Check-Out Complete",
                JOptionPane.INFORMATION_MESSAGE
            );
            handleSearch(); // Refresh details
        } else {
            JOptionPane.showMessageDialog(this, result, "Check-Out Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
