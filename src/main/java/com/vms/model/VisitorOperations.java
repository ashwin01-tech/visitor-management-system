package com.vms.model;

import java.util.List;

/**
 * VisitorOperations Interface - Demonstrates ABSTRACTION in OOP.
 * 
 * This interface defines the contract for operations that can be performed
 * on visitors. Different user roles implement this interface differently,
 * demonstrating POLYMORPHISM.
 * 
 * OOP Concept: Abstraction - Defines what operations are available without
 * specifying how they are implemented.
 */
public interface VisitorOperations {

    /**
     * Returns the list of operations allowed for this user role.
     * 
     * @return list of allowed operation names
     */
    List<String> getAllowedOperations();

    /**
     * Checks whether the current role can manage users.
     * 
     * @return true if user management is allowed
     */
    boolean canManageUsers();

    /**
     * Checks whether the current role can manage visitor records.
     * 
     * @return true if visitor management is allowed
     */
    boolean canManageVisitors();

    /**
     * Checks whether the current role can generate reports.
     * 
     * @return true if report generation is allowed
     */
    boolean canGenerateReports();

    /**
     * Checks whether the current role can perform check-in operations.
     * 
     * @return true if check-in is allowed
     */
    boolean canCheckInVisitors();

    /**
     * Checks whether the current role can perform check-out operations.
     * 
     * @return true if check-out is allowed
     */
    boolean canCheckOutVisitors();
}
