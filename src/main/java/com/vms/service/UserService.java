package com.vms.service;

import com.vms.dao.UserDAO;
import com.vms.model.User;

import java.util.List;

/**
 * UserService - Service layer for user management business logic.
 * 
 * This class provides business-level operations for managing user accounts.
 * It delegates data access to the UserDAO and adds validation logic.
 * 
 * Design Pattern: Service Layer - separates business logic from data access.
 */
public class UserService {

    private final UserDAO userDAO;

    /**
     * Constructor - initializes the UserDAO dependency.
     */
    public UserService() {
        this.userDAO = new UserDAO();
    }

    /**
     * Retrieves all users.
     * 
     * @return list of all User objects
     */
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    /**
     * Retrieves a user by ID.
     * 
     * @param id the user's database ID
     * @return the User object or null
     */
    public User getUserById(int id) {
        return userDAO.getUserById(id);
    }

    /**
     * Adds a new user after validating uniqueness.
     * 
     * @param fullName the full name
     * @param username the username
     * @param password the password
     * @param role     the role
     * @return result message ("SUCCESS" or error description)
     */
    public String addUser(String fullName, String username, String password, String role) {
        // Check for duplicate username
        if (userDAO.usernameExists(username)) {
            return "Username '" + username + "' already exists. Please choose a different username.";
        }

        if (userDAO.addUser(fullName, username, password, role)) {
            return "SUCCESS";
        }
        return "Failed to add user. Please try again.";
    }

    /**
     * Updates an existing user after validating uniqueness.
     * 
     * @param id       the user's database ID
     * @param fullName the updated full name
     * @param username the updated username
     * @param password the updated password
     * @param role     the updated role
     * @return result message ("SUCCESS" or error description)
     */
    public String updateUser(int id, String fullName, String username, String password, String role) {
        // Check for duplicate username (excluding current user)
        if (userDAO.usernameExistsForOther(username, id)) {
            return "Username '" + username + "' is already taken by another user.";
        }

        if (userDAO.updateUser(id, fullName, username, password, role)) {
            return "SUCCESS";
        }
        return "Failed to update user. Please try again.";
    }

    /**
     * Deletes a user by ID.
     * 
     * @param id the user's database ID
     * @return true if deletion was successful
     */
    public boolean deleteUser(int id) {
        return userDAO.deleteUser(id);
    }

    /**
     * Checks if a username exists.
     * 
     * @param username the username to check
     * @return true if the username exists
     */
    public boolean usernameExists(String username) {
        return userDAO.usernameExists(username);
    }
}
