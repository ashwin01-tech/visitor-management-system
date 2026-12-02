package com.vms;

import com.vms.database.DatabaseInitializer;
import com.vms.ui.LoginFrame;

import javax.swing.*;

/**
 * Main - Entry point for the Visitor Management System desktop application.
 */
public class Main {

    public static void main(String[] args) {
        // Set Look and Feel for modern native UI rendering
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set System Look & Feel, falling back to default: " + e.getMessage());
        }

        // Initialize SQLite Database and Schema Tables
        System.out.println("Initializing Visitor Management System Database...");
        DatabaseInitializer.initialize();
        System.out.println("Database initialization completed successfully.");

        // Launch Application GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}
