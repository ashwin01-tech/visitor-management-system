package com.vms.service;

import com.vms.dao.UserDAO;
import com.vms.model.User;

/**
 * AuthenticationService - Service layer for user authentication.
 * 
 * This class manages the authentication process and maintains the current
 * user session. It delegates database operations to the UserDAO.
 * 
 * Design Pattern: Service Layer - separates business logic from data access and UI.
 */
public class AuthenticationService {

    private final UserDAO userDAO;
    private User currentUser;

    /**
     * Constructor - initializes the UserDAO dependency.
     */
    public AuthenticationService() {
        this.userDAO = new UserDAO();
    }

    /**
     * Authenticates a user and establishes a session.
     * 
     * @param username the username
     * @param password the password
     * @return the authenticated User object, or null if authentication fails
     */
    public User login(String username, String password) {
        User user = userDAO.authenticate(username, password);
        if (user != null) {
            this.currentUser = user;
            System.out.println("User logged in: " + user);
        }
        return user;
    }

    /**
     * Logs out the current user and clears the session.
     */
    public void logout() {
        if (currentUser != null) {
            System.out.println("User logged out: " + currentUser.getUsername());
            this.currentUser = null;
        }
    }

    /**
     * Returns the currently logged-in user.
     * 
     * @return the current User, or null if not logged in
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Checks if a user is currently logged in.
     * 
     * @return true if a user is logged in
     */
    public boolean isLoggedIn() {
        return currentUser != null;
    }

    /**
     * Checks if the current user has a specific role.
     * 
     * @param role the role to check
     * @return true if the current user has the specified role
     */
    public boolean hasRole(String role) {
        return currentUser != null && currentUser.getRole().equalsIgnoreCase(role);
    }
}
