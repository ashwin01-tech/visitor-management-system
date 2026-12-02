package com.vms.ui;

import com.vms.model.User;
import com.vms.service.AuthenticationService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * LoginFrame - Professional login screen for the Visitor Management System.
 * 
 * Provides authentication for Admin and Receptionist roles,
 * and allows visitors to access the registration form.
 * 
 * Java Swing Components: JFrame, JPanel, JLabel, JTextField, JPasswordField,
 *                         JComboBox, JButton, JOptionPane
 * Layouts: BorderLayout, GridBagLayout
 */
public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    private final AuthenticationService authService;

    public LoginFrame() {
        this.authService = new AuthenticationService();
        initializeUI();
    }

    /**
     * Initializes the login screen UI.
     */
    private void initializeUI() {
        setTitle("Visitor Management System - Login");
        setSize(950, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Main container
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Left side - gradient branding panel
        JPanel brandPanel = createBrandPanel();
        mainPanel.add(brandPanel, BorderLayout.WEST);

        // Right side - login form
        JPanel loginPanel = createLoginPanel();
        mainPanel.add(loginPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    /**
     * Creates the left branding panel with gradient background.
     */
    private JPanel createBrandPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(
                    0, 0, UIConstants.PRIMARY_DARK,
                    0, getHeight(), new Color(41, 128, 185)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setPreferredSize(new Dimension(400, 580));
        panel.setLayout(new GridBagLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);

        // Icon placeholder (shield icon using text)
        JLabel iconLabel = new JLabel("\u26E8");
        iconLabel.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 64));
        iconLabel.setForeground(Color.WHITE);
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Title
        JLabel titleLabel = new JLabel("Visitor Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel2 = new JLabel("System");
        titleLabel2.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel2.setForeground(Color.WHITE);
        titleLabel2.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Secure. Efficient. Professional.");
        subtitleLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        subtitleLabel.setForeground(new Color(189, 195, 199));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Divider
        JPanel divider = new JPanel();
        divider.setBackground(new Color(255, 255, 255, 60));
        divider.setMaximumSize(new Dimension(100, 2));
        divider.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Description
        JLabel descLabel = new JLabel("<html><div style='text-align:center;width:250px;'>"
            + "Streamline visitor registration, tracking, and management with our comprehensive solution."
            + "</div></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(189, 195, 199));
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        contentPanel.add(iconLabel);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(titleLabel);
        contentPanel.add(titleLabel2);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(divider);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(subtitleLabel);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(descLabel);

        panel.add(contentPanel);
        return panel;
    }

    /**
     * Creates the right login form panel.
     */
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);

        JPanel formContainer = new JPanel();
        formContainer.setLayout(new BoxLayout(formContainer, BoxLayout.Y_AXIS));
        formContainer.setBackground(Color.WHITE);
        formContainer.setPreferredSize(new Dimension(350, 420));

        // Welcome heading
        JLabel welcomeLabel = new JLabel("Welcome Back");
        welcomeLabel.setFont(UIConstants.FONT_TITLE);
        welcomeLabel.setForeground(UIConstants.TEXT_PRIMARY);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel signInLabel = new JLabel("Sign in to continue");
        signInLabel.setFont(UIConstants.FONT_BODY);
        signInLabel.setForeground(UIConstants.TEXT_SECONDARY);
        signInLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Username field
        JLabel usernameLabel = createFieldLabel("Username");
        usernameField = createStyledField();

        // Password field
        JLabel passwordLabel = createFieldLabel("Password");
        passwordField = new JPasswordField();
        passwordField.setFont(UIConstants.FONT_BODY);
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));

        // Add Enter key listener to password field
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleLogin();
                }
            }
        });

        // Role dropdown
        JLabel roleLabel = createFieldLabel("Login As");
        String[] roles = {"ADMIN", "RECEPTIONIST", "VISITOR"};
        roleComboBox = new JComboBox<>(roles);
        roleComboBox.setFont(UIConstants.FONT_BODY);
        roleComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        roleComboBox.setBackground(Color.WHITE);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JButton loginButton = UIConstants.createPrimaryButton("Login");
        loginButton.setPreferredSize(new Dimension(110, 40));
        loginButton.addActionListener((ActionEvent e) -> handleLogin());

        JButton clearButton = UIConstants.createSecondaryButton("Clear");
        clearButton.setPreferredSize(new Dimension(110, 40));
        clearButton.addActionListener((ActionEvent e) -> handleClear());

        JButton exitButton = UIConstants.createDangerButton("Exit");
        exitButton.setPreferredSize(new Dimension(110, 40));
        exitButton.addActionListener((ActionEvent e) -> handleExit());

        buttonPanel.add(loginButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        // Assemble form
        formContainer.add(welcomeLabel);
        formContainer.add(Box.createVerticalStrut(5));
        formContainer.add(signInLabel);
        formContainer.add(Box.createVerticalStrut(25));
        formContainer.add(usernameLabel);
        formContainer.add(Box.createVerticalStrut(5));
        formContainer.add(usernameField);
        formContainer.add(Box.createVerticalStrut(15));
        formContainer.add(passwordLabel);
        formContainer.add(Box.createVerticalStrut(5));
        formContainer.add(passwordField);
        formContainer.add(Box.createVerticalStrut(15));
        formContainer.add(roleLabel);
        formContainer.add(Box.createVerticalStrut(5));
        formContainer.add(roleComboBox);
        formContainer.add(Box.createVerticalStrut(25));
        formContainer.add(buttonPanel);

        // Default credentials hint
        JLabel hintLabel = new JLabel("<html><span style='color:#7f8c8d;font-size:10px;'>"
            + "Default: admin/admin123 | receptionist/reception123"
            + "</span></html>");
        hintLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formContainer.add(Box.createVerticalStrut(15));
        formContainer.add(hintLabel);

        panel.add(formContainer);
        return panel;
    }

    /**
     * Creates a styled field label.
     */
    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(UIConstants.FONT_BODY_BOLD);
        label.setForeground(UIConstants.TEXT_PRIMARY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    /**
     * Creates a styled text field.
     */
    private JTextField createStyledField() {
        JTextField field = new JTextField();
        field.setFont(UIConstants.FONT_BODY);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));
        return field;
    }

    /**
     * Handles the login button click.
     * Validates credentials and opens the appropriate dashboard.
     */
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String selectedRole = (String) roleComboBox.getSelectedItem();

        // Validation
        if (username.isEmpty()) {
            showError("Please enter your username.");
            usernameField.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            showError("Please enter your password.");
            passwordField.requestFocus();
            return;
        }

        // Handle Visitor role - no authentication needed
        if ("VISITOR".equals(selectedRole)) {
            dispose();
            new VisitorRegistrationFrame().setVisible(true);
            return;
        }

        // Authenticate for Admin/Receptionist
        User user = authService.login(username, password);

        if (user == null) {
            showError("Invalid username or password. Please try again.");
            passwordField.setText("");
            passwordField.requestFocus();
            return;
        }

        // Verify role matches
        if (!user.getRole().equalsIgnoreCase(selectedRole)) {
            showError("Access denied. Your account does not have the '" + selectedRole + "' role.");
            authService.logout();
            return;
        }

        // Success - open appropriate dashboard
        dispose();
        if ("ADMIN".equalsIgnoreCase(user.getRole())) {
            new AdminDashboard(user, authService).setVisible(true);
        } else {
            new ReceptionistDashboard(user, authService).setVisible(true);
        }
    }

    /**
     * Clears all input fields.
     */
    private void handleClear() {
        usernameField.setText("");
        passwordField.setText("");
        roleComboBox.setSelectedIndex(0);
        usernameField.requestFocus();
    }

    /**
     * Exits the application with confirmation.
     */
    private void handleExit() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    /**
     * Displays an error message dialog.
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Login Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
