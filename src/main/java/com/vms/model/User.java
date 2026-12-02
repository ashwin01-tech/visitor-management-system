package com.vms.model;

import java.util.List;

/**
 * User Abstract Class - Demonstrates ABSTRACTION, ENCAPSULATION, and INHERITANCE in OOP.
 * 
 * This is the base class for all user types in the system.
 * It implements the Authenticatable interface and provides common functionality.
 * 
 * OOP Concepts:
 * - ENCAPSULATION: Private fields with public getters/setters protect data integrity.
 * - ABSTRACTION: Abstract methods force subclasses to provide specific implementations.
 * - INHERITANCE: Admin and Receptionist classes inherit from this class.
 */
public abstract class User implements Authenticatable {

    // Encapsulated fields - private access ensures data protection
    private int id;
    private String username;
    private String password;
    private String role;
    private String fullName;
    private String createdAt;

    /**
     * Default constructor.
     */
    public User() {
    }

    /**
     * Parameterized constructor for creating a User with all fields.
     * 
     * @param id       the user's database ID
     * @param username the username for login
     * @param password the password for authentication
     * @param role     the role (ADMIN or RECEPTIONIST)
     * @param fullName the full name of the user
     */
    public User(int id, String username, String password, String role, String fullName) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.fullName = fullName;
    }

    // ==================== Authenticatable Interface Implementation ====================

    /**
     * Authenticates by comparing the provided password with the stored password.
     * Demonstrates POLYMORPHISM - this method can be overridden by subclasses.
     * 
     * @param password the password to verify
     * @return true if passwords match
     */
    @Override
    public boolean authenticate(String password) {
        return this.password != null && this.password.equals(password);
    }

    @Override
    public String getRole() {
        return this.role;
    }

    // ==================== Abstract Methods ====================

    /**
     * Abstract method - subclasses must define their own permissions.
     * Demonstrates ABSTRACTION - each role defines its own set of permissions.
     * 
     * @return list of permission strings
     */
    public abstract List<String> getPermissions();

    /**
     * Abstract method - subclasses define their navigation menu items.
     * 
     * @return list of menu item names
     */
    public abstract List<String> getMenuItems();

    // ==================== Encapsulated Getters and Setters ====================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    // ==================== Polymorphism - toString Override ====================

    /**
     * Demonstrates POLYMORPHISM - overriding Object's toString method.
     */
    @Override
    public String toString() {
        return String.format("User[id=%d, username='%s', role='%s', fullName='%s']",
                id, username, role, fullName);
    }

    /**
     * Demonstrates POLYMORPHISM - overriding Object's equals method.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User other = (User) obj;
        return this.id == other.id && this.username.equals(other.username);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, username);
    }
}
