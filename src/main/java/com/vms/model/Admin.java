package com.vms.model;

import java.util.Arrays;
import java.util.List;

/**
 * Admin Class - Demonstrates INHERITANCE and POLYMORPHISM in OOP.
 * 
 * This class extends User (INHERITANCE) and implements VisitorOperations (INTERFACE).
 * It provides admin-specific implementations of abstract and interface methods (POLYMORPHISM).
 * 
 * OOP Concepts:
 * - INHERITANCE: Extends the abstract User class, inheriting common properties and methods.
 * - POLYMORPHISM: Provides its own implementation of abstract methods like getPermissions().
 * - INTERFACE IMPLEMENTATION: Implements VisitorOperations to define admin capabilities.
 */
public class Admin extends User implements VisitorOperations {

    /**
     * Default constructor.
     */
    public Admin() {
        setRole("ADMIN");
    }

    /**
     * Parameterized constructor.
     * Calls the parent (User) constructor using super() - INHERITANCE.
     */
    public Admin(int id, String username, String password, String fullName) {
        super(id, username, password, "ADMIN", fullName);
    }

    // ==================== Authenticatable Interface - POLYMORPHISM ====================

    /**
     * Returns the dashboard title specific to Admin.
     * Demonstrates POLYMORPHISM - different implementation from Receptionist.
     */
    @Override
    public String getDashboardTitle() {
        return "Admin Dashboard";
    }

    // ==================== Abstract Method Implementations - POLYMORPHISM ====================

    /**
     * Returns the full list of admin permissions.
     * Admin has the highest level of access.
     */
    @Override
    public List<String> getPermissions() {
        return Arrays.asList(
            "MANAGE_USERS",
            "ADD_USER",
            "UPDATE_USER",
            "DELETE_USER",
            "MANAGE_VISITORS",
            "VIEW_ALL_VISITORS",
            "SEARCH_VISITORS",
            "VIEW_CURRENT_VISITORS",
            "VIEW_VISITOR_HISTORY",
            "GENERATE_REPORTS",
            "VIEW_STATISTICS"
        );
    }

    /**
     * Returns navigation menu items for the admin dashboard.
     */
    @Override
    public List<String> getMenuItems() {
        return Arrays.asList(
            "Dashboard",
            "Visitors",
            "Current Visitors",
            "Visitor History",
            "Users",
            "Reports",
            "Logout"
        );
    }

    // ==================== VisitorOperations Interface - POLYMORPHISM ====================

    @Override
    public List<String> getAllowedOperations() {
        return Arrays.asList(
            "View All Visitors",
            "Add Visitor",
            "Update Visitor",
            "Delete Visitor",
            "Search Visitors",
            "View Current Visitors",
            "View Visitor History",
            "Generate Reports",
            "Manage Users"
        );
    }

    @Override
    public boolean canManageUsers() {
        return true; // Admin can manage users
    }

    @Override
    public boolean canManageVisitors() {
        return true; // Admin can manage visitor records
    }

    @Override
    public boolean canGenerateReports() {
        return true; // Admin can generate reports
    }

    @Override
    public boolean canCheckInVisitors() {
        return true; // Admin can check in visitors
    }

    @Override
    public boolean canCheckOutVisitors() {
        return true; // Admin can check out visitors
    }

    /**
     * Demonstrates POLYMORPHISM - toString specific to Admin.
     */
    @Override
    public String toString() {
        return String.format("Admin[id=%d, username='%s', fullName='%s']",
                getId(), getUsername(), getFullName());
    }
}
