package com.vms.model;

/**
 * Authenticatable Interface - Demonstrates ABSTRACTION in OOP.
 * 
 * This interface defines the contract for any entity that can be authenticated
 * in the Visitor Management System. Classes implementing this interface must
 * provide their own authentication logic.
 * 
 * OOP Concept: Abstraction - Hides implementation details and exposes only
 * the essential features (method signatures) to the outside world.
 */
public interface Authenticatable {

    /**
     * Authenticates the user by verifying the provided password.
     * 
     * @param password the password to verify
     * @return true if authentication is successful, false otherwise
     */
    boolean authenticate(String password);

    /**
     * Returns the role of the authenticated entity.
     * 
     * @return the role as a String (e.g., "ADMIN", "RECEPTIONIST")
     */
    String getRole();

    /**
     * Returns the title to display on the dashboard for this user type.
     * 
     * @return the dashboard title
     */
    String getDashboardTitle();
}
