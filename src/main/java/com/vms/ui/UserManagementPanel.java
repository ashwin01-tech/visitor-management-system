package com.vms.ui;

import com.vms.model.User;
import com.vms.service.UserService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * UserManagementPanel - Admin-only control panel for managing user accounts (CRUD operations).
 */
public class UserManagementPanel extends JPanel {

    private final UserService userService;
    private JTable userTable;
    private DefaultTableModel tableModel;

    public UserManagementPanel() {
        this.userService = new UserService();
        initializeUI();
        refreshData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(15, 15));
        setBackground(UIConstants.BG_MAIN);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel titleLbl = new JLabel("System User Management");
        titleLbl.setFont(UIConstants.FONT_TITLE);
        titleLbl.setForeground(UIConstants.TEXT_PRIMARY);

        JLabel subLbl = new JLabel("Manage administrator and receptionist login accounts");
        subLbl.setFont(UIConstants.FONT_BODY);
        subLbl.setForeground(UIConstants.TEXT_SECONDARY);

        titlePanel.add(titleLbl);
        titlePanel.add(Box.createVerticalStrut(3));
        titlePanel.add(subLbl);

        // Buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionPanel.setOpaque(false);

        JButton addUserBtn = UIConstants.createPrimaryButton("+ Add New User");
        addUserBtn.setPreferredSize(new Dimension(140, 34));
        addUserBtn.addActionListener(e -> showUserDialog(null));

        JButton editUserBtn = UIConstants.createSecondaryButton("Edit User");
        editUserBtn.setPreferredSize(new Dimension(100, 34));
        editUserBtn.addActionListener(e -> handleEditUser());

        JButton deleteUserBtn = UIConstants.createDangerButton("Delete User");
        deleteUserBtn.setPreferredSize(new Dimension(110, 34));
        deleteUserBtn.addActionListener(e -> handleDeleteUser());

        JButton refreshBtn = UIConstants.createSecondaryButton("Refresh");
        refreshBtn.setPreferredSize(new Dimension(90, 34));
        refreshBtn.addActionListener(e -> refreshData());

        actionPanel.add(addUserBtn);
        actionPanel.add(editUserBtn);
        actionPanel.add(deleteUserBtn);
        actionPanel.add(refreshBtn);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(actionPanel, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Center Table Card
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        String[] columns = {"User ID", "Full Name", "Username", "Role", "Created At"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        userTable = new JTable(tableModel);
        userTable.setFont(UIConstants.FONT_BODY);
        userTable.setRowHeight(36);
        userTable.setSelectionBackground(UIConstants.PRIMARY_LIGHT);
        userTable.setSelectionForeground(UIConstants.TEXT_PRIMARY);
        userTable.getTableHeader().setFont(UIConstants.FONT_BODY_BOLD);
        userTable.getTableHeader().setBackground(new Color(240, 243, 246));
        userTable.getTableHeader().setForeground(UIConstants.TEXT_PRIMARY);

        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tableCard.add(scrollPane, BorderLayout.CENTER);

        add(tableCard, BorderLayout.CENTER);
    }

    public void refreshData() {
        tableModel.setRowCount(0);
        List<User> users = userService.getAllUsers();
        for (User u : users) {
            tableModel.addRow(new Object[]{
                u.getId(),
                u.getFullName(),
                u.getUsername(),
                u.getRole(),
                u.getCreatedAt() != null ? u.getCreatedAt() : "-"
            });
        }
    }

    private void handleEditUser() {
        int row = userTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int userId = (int) tableModel.getValueAt(row, 0);
        User user = userService.getUserById(userId);
        if (user != null) {
            showUserDialog(user);
        }
    }

    private void handleDeleteUser() {
        int row = userTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int userId = (int) tableModel.getValueAt(row, 0);
        String username = (String) tableModel.getValueAt(row, 2);

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete user '" + username + "'? This action cannot be undone.",
            "Confirm Delete User",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            if (userService.deleteUser(userId)) {
                JOptionPane.showMessageDialog(this, "User deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete user.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showUserDialog(User existingUser) {
        boolean isEdit = existingUser != null;
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), isEdit ? "Edit User Account" : "Add New User Account", true);
        dialog.setSize(400, 380);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 15));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        form.setBackground(Color.WHITE);

        JTextField nameField = new JTextField(isEdit ? existingUser.getFullName() : "");
        JTextField userField = new JTextField(isEdit ? existingUser.getUsername() : "");
        JPasswordField passField = new JPasswordField(isEdit ? existingUser.getPassword() : "");
        String[] roles = {"ADMIN", "RECEPTIONIST"};
        JComboBox<String> roleCombo = new JComboBox<>(roles);
        if (isEdit) {
            roleCombo.setSelectedItem(existingUser.getRole());
        }

        form.add(new JLabel("Full Name:"));
        form.add(nameField);
        form.add(new JLabel("Username:"));
        form.add(userField);
        form.add(new JLabel("Password:"));
        form.add(passField);
        form.add(new JLabel("System Role:"));
        form.add(roleCombo);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setBackground(UIConstants.BG_MAIN);

        JButton saveBtn = UIConstants.createPrimaryButton(isEdit ? "Update" : "Save");
        saveBtn.addActionListener(e -> {
            String fullName = nameField.getText().trim();
            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();
            String role = (String) roleCombo.getSelectedItem();

            if (fullName.isEmpty() || username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "All fields are required.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String result;
            if (isEdit) {
                result = userService.updateUser(existingUser.getId(), fullName, username, password, role);
            } else {
                result = userService.addUser(fullName, username, password, role);
            }

            if ("SUCCESS".equals(result)) {
                JOptionPane.showMessageDialog(dialog, "User account " + (isEdit ? "updated" : "created") + " successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(dialog, result, "Save Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelBtn = UIConstants.createSecondaryButton("Cancel");
        cancelBtn.addActionListener(e -> dialog.dispose());

        btnPanel.add(saveBtn);
        btnPanel.add(cancelBtn);

        dialog.add(form, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
}
