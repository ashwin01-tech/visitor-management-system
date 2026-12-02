package com.vms.model;

import java.util.Arrays;
import java.util.List;

/**
 * Receptionist Class - Demonstrates INHERITANCE and POLYMORPHISM in OOP.
 * 
 * This class extends User (INHERITANCE) and implements VisitorOperations (INTERFACE).
 * It provides receptionist-specific implementations that differ from Admin (POLYMORPHISM).
 * 
 * OOP Concepts:
 * - INHERITANCE: Extends the abstract User class.
 * - POLYMORPHISM: Same method signatures as Admin but different behavior.
 * - INTERFACE IMPLEMENTATION: Implements VisitorOperations with restricted capabilities.
 */
public class Receptionist extends User implements VisitorOperations {

    /**
     * Default constructor.
     */
    public Receptionist() {
        setRole("RECEPTIONIST");
    }

    /**
     * Parameterized constructor.
     * Calls the parent (User) constructor using super() - INHERITANCE.
     */
    public Receptionist(int id, String username, String password, String fullName) {
        super(id, username, password, "RECEPTIONIST", fullName);
    }

    // ==================== Authenticatable Interface - POLYMORPHISM ====================

    /**
     * Returns the dashboard title specific to Receptionist.
     * Demonstrates POLYMORPHISM - different result from Admin's getDashboardTitle().
     */
    @Override
    public String getDashboardTitle() {
        return "Receptionist Dashboard";
    }

    // ==================== Abstract Method Implementations - POLYMORPHISM ====================

    /**
     * Returns the list of receptionist permissions.
     * Receptionist has fewer permissions compared to Admin.
     */
    @Override
    public List<String> getPermissions() {
        return Arrays.asList(
            "REGISTER_VISITOR",
            "CHECK_IN_VISITOR",
            "CHECK_OUT_VISITOR",
            "SEARCH_VISITORS",
            "VIEW_CURRENT_VISITORS",
            "VIEW_VISITOR_HISTORY"
        );
    }

    /**
     * Returns navigation menu items for the receptionist dashboard.
     */
    @Override
    public List<String> getMenuItems() {
        return Arrays.asList(
            "Dashboard",
            "Register Visitor",
            "Check-In",
            "Check-Out",
            "Current Visitors",
            "Visitor History",
            "Logout"
        );
    }

    // ==================== VisitorOperations Interface - POLYMORPHISM ====================

    @Override
    public List<String> getAllowedOperations() {
        return Arrays.asList(
            "Register Visitor",
            "Check-In Visitor",
            "Check-Out Visitor",
            "Search Visitors",
            "View Current Visitors",
            "View Visitor History"
        );
    }

    @Override
    public boolean canManageUsers() {
        return false; // Receptionist cannot manage users
    }

    @Override
    public boolean canManageVisitors() {
        return true; // Receptionist can manage visitors (register, check-in/out)
    }

    @Override
    public boolean canGenerateReports() {
        return false; // Receptionist cannot generate reports
    }

    @Override
    public boolean canCheckInVisitors() {
        return true; // Receptionist can check in visitors
    }

    @Override
    public boolean canCheckOutVisitors() {
        return true; // Receptionist can check out visitors
    }

    /**
     * Demonstrates POLYMORPHISM - toString specific to Receptionist.
     */
    @Override
    public String toString() {
        return String.format("Receptionist[id=%d, username='%s', fullName='%s']",
                getId(), getUsername(), getFullName());
    }
}
