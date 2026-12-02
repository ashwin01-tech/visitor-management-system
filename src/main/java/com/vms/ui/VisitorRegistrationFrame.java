package com.vms.ui;

import com.vms.model.Visitor;
import com.vms.service.VisitorService;
import com.vms.util.ValidationUtil;

import javax.swing.*;
import java.awt.*;

/**
 * VisitorRegistrationFrame - Standalone visitor registration window.
 * 
 * This frame is used when a visitor selects the "VISITOR" role on the login screen.
 * It provides a form for registering visitor details and shows the generated Visitor ID.
 * Also used as a panel within the ReceptionistDashboard.
 * 
 * Java Swing Components: JFrame, JPanel, JTextField, JButton, JOptionPane
 * Layouts: BorderLayout, GridBagLayout
 */
public class VisitorRegistrationFrame extends JFrame {

    private JTextField nameField;
    private JTextField contactField;
    private JTextField emailField;
    private JTextField addressField;
    private JTextField purposeField;
    private JTextField personField;
    private final VisitorService visitorService;

    public VisitorRegistrationFrame() {
        this.visitorService = new VisitorService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Visitor Management System - Visitor Registration");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIConstants.BG_LIGHT);

        // Header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form
        JPanel formPanel = createFormPanel();
        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Bottom - back to login
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(UIConstants.BG_LIGHT);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        JButton backButton = UIConstants.createSecondaryButton("← Back to Login");
        backButton.setPreferredSize(new Dimension(160, 36));
        backButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        bottomPanel.add(backButton);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(
                    0, 0, UIConstants.PRIMARY_DARK,
                    getWidth(), 0, UIConstants.PRIMARY_BLUE
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(700, 80));
        header.setLayout(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JLabel titleLabel = new JLabel("Visitor Registration");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Please fill in your details below");
        subtitleLabel.setFont(UIConstants.FONT_SMALL);
        subtitleLabel.setForeground(new Color(189, 195, 199));

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        textPanel.add(titleLabel, BorderLayout.CENTER);
        textPanel.add(subtitleLabel, BorderLayout.SOUTH);

        header.add(textPanel, BorderLayout.WEST);
        return header;
    }

    private JPanel createFormPanel() {
        JPanel outerPanel = new JPanel(new GridBagLayout());
        outerPanel.setBackground(UIConstants.BG_LIGHT);

        JPanel card = UIConstants.createCardPanel();
        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(580, 380));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Row 0 - Full Name
        gbc.gridx = 0; gbc.gridy = 0;
        card.add(UIConstants.createLabel("Full Name *"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        nameField = UIConstants.createStyledTextField();
        card.add(nameField, gbc);

        // Row 1 - Contact
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        card.add(UIConstants.createLabel("Contact Number *"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        contactField = UIConstants.createStyledTextField();
        card.add(contactField, gbc);

        // Row 2 - Email
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        card.add(UIConstants.createLabel("Email *"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        emailField = UIConstants.createStyledTextField();
        card.add(emailField, gbc);

        // Row 3 - Address
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        card.add(UIConstants.createLabel("Address *"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        addressField = UIConstants.createStyledTextField();
        card.add(addressField, gbc);

        // Row 4 - Purpose
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        card.add(UIConstants.createLabel("Purpose of Visit *"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        purposeField = UIConstants.createStyledTextField();
        card.add(purposeField, gbc);

        // Row 5 - Person to Meet
        gbc.gridx = 0; gbc.gridy = 5; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        card.add(UIConstants.createLabel("Person to Meet *"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        personField = UIConstants.createStyledTextField();
        card.add(personField, gbc);

        // Row 6 - Buttons
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 10, 8, 10);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(UIConstants.BG_WHITE);

        JButton registerButton = UIConstants.createSuccessButton("Register");
        registerButton.setPreferredSize(new Dimension(140, 40));
        registerButton.addActionListener(e -> handleRegister());

        JButton clearButton = UIConstants.createSecondaryButton("Clear");
        clearButton.setPreferredSize(new Dimension(140, 40));
        clearButton.addActionListener(e -> handleClear());

        buttonPanel.add(registerButton);
        buttonPanel.add(clearButton);
        card.add(buttonPanel, gbc);

        outerPanel.add(card);
        return outerPanel;
    }

    private void handleRegister() {
        String name = nameField.getText().trim();
        String contact = contactField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();
        String purpose = purposeField.getText().trim();
        String person = personField.getText().trim();

        // Validate
        String error = ValidationUtil.validateVisitorForm(name, contact, email, address, purpose, person);
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Create visitor and register
        Visitor visitor = new Visitor(name, contact, email, address, purpose, person);
        String visitorId = visitorService.registerVisitor(visitor);

        if (visitorId != null) {
            JOptionPane.showMessageDialog(this,
                "Registration Successful!\n\n"
                + "Your Visitor ID: " + visitorId + "\n"
                + "Status: Pending\n\n"
                + "Please keep your Visitor ID for reference.\n"
                + "The receptionist will process your entry.",
                "Registration Complete",
                JOptionPane.INFORMATION_MESSAGE
            );
            handleClear();
        } else {
            JOptionPane.showMessageDialog(this,
                "Registration failed. Please try again.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void handleClear() {
        nameField.setText("");
        contactField.setText("");
        emailField.setText("");
        addressField.setText("");
        purposeField.setText("");
        personField.setText("");
        nameField.requestFocus();
    }
}
