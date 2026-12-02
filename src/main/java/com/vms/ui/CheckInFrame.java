package com.vms.ui;

import com.vms.model.Visitor;
import com.vms.service.VisitorService;

import javax.swing.*;
import java.awt.*;

/**
 * CheckInFrame - Panel for checking in visitors.
 * 
 * The receptionist enters a Visitor ID, the system displays visitor details,
 * and allows approval/check-in if the visitor is in a valid state.
 */
public class CheckInFrame extends JPanel {

    private JTextField visitorIdField;
    private JLabel nameValue, contactValue, purposeValue, personValue, statusValue;
    private JButton searchButton, checkInButton, approveButton;
    private JPanel detailsCard;
    private final VisitorService visitorService;
    private Visitor currentVisitor;

    public CheckInFrame() {
        this.visitorService = new VisitorService();
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        setBackground(UIConstants.BG_LIGHT);

        // Header
        JPanel header = createHeader("Check-In Visitor", "Search a visitor by their ID to check them in");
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

    private JPanel createHeader(String title, String subtitle) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UIConstants.BG_WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, UIConstants.BORDER_LIGHT),
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(UIConstants.FONT_SUBTITLE);
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);

        JLabel subtitleLabel = new JLabel(subtitle);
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
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 350));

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
        statusValue = createValueLabel();

        addDetailRow(grid, gbc, 0, "Full Name:", nameValue);
        addDetailRow(grid, gbc, 1, "Contact:", contactValue);
        addDetailRow(grid, gbc, 2, "Purpose:", purposeValue);
        addDetailRow(grid, gbc, 3, "Person to Meet:", personValue);
        addDetailRow(grid, gbc, 4, "Status:", statusValue);

        card.add(grid, BorderLayout.CENTER);

        // Action buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonPanel.setBackground(UIConstants.BG_WHITE);

        approveButton = UIConstants.createPrimaryButton("Approve");
        approveButton.addActionListener(e -> handleApprove());

        checkInButton = UIConstants.createSuccessButton("Check-In");
        checkInButton.setPreferredSize(new Dimension(150, 40));
        checkInButton.addActionListener(e -> handleCheckIn());

        buttonPanel.add(approveButton);
        buttonPanel.add(checkInButton);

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
        statusValue.setText(currentVisitor.getStatus());

        // Color-code status
        switch (currentVisitor.getStatus()) {
            case "Pending" -> statusValue.setForeground(UIConstants.ACCENT_ORANGE);
            case "Approved" -> statusValue.setForeground(UIConstants.PRIMARY_BLUE);
            case "Checked-In" -> statusValue.setForeground(UIConstants.ACCENT_GREEN);
            case "Checked-Out" -> statusValue.setForeground(UIConstants.TEXT_SECONDARY);
            case "Rejected" -> statusValue.setForeground(UIConstants.ACCENT_RED);
            default -> statusValue.setForeground(UIConstants.TEXT_PRIMARY);
        }

        // Enable/disable buttons based on status
        approveButton.setEnabled(currentVisitor.isPending());
        checkInButton.setEnabled(currentVisitor.isPending() || currentVisitor.isApproved());

        detailsCard.setVisible(true);
        revalidate();
        repaint();
    }

    private void handleApprove() {
        if (currentVisitor == null) return;

        if (visitorService.approveVisitor(currentVisitor.getVisitorId())) {
            JOptionPane.showMessageDialog(this, "Visitor approved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            handleSearch(); // Refresh
        } else {
            JOptionPane.showMessageDialog(this, "Failed to approve visitor.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleCheckIn() {
        if (currentVisitor == null) return;

        String result = visitorService.checkInVisitor(currentVisitor.getVisitorId());
        if ("SUCCESS".equals(result)) {
            JOptionPane.showMessageDialog(this,
                "Visitor checked in successfully!\n\n"
                + "Name: " + currentVisitor.getFullName() + "\n"
                + "Visitor ID: " + currentVisitor.getVisitorId(),
                "Check-In Complete",
                JOptionPane.INFORMATION_MESSAGE
            );
            handleSearch(); // Refresh details
        } else {
            JOptionPane.showMessageDialog(this, result, "Check-In Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
