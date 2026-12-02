package com.vms.util;

/**
 * ValidationUtil - Utility class for input validation.
 * 
 * Contains static methods for validating user input across the application.
 * All methods are static to allow usage without creating an instance.
 * 
 * Exception Handling: Returns boolean results or error messages instead of throwing
 * exceptions, allowing the UI to display user-friendly error messages.
 */
public class ValidationUtil {

    /**
     * Validates that a string is not null and not empty after trimming.
     * 
     * @param value the string to validate
     * @return true if the string has content
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Validates a person's name.
     * Name must not be empty and should contain only letters, spaces, and dots.
     * 
     * @param name the name to validate
     * @return true if the name is valid
     */
    public static boolean isValidName(String name) {
        if (!isNotEmpty(name)) return false;
        // Allow letters, spaces, and dots (for initials like "K. Kumar")
        return name.trim().matches("[a-zA-Z\\s.]+");
    }

    /**
     * Validates a phone/contact number.
     * For Indian numbers, accepts exactly 10 digits.
     * 
     * @param contact the contact number to validate
     * @return true if the contact number is valid
     */
    public static boolean isValidContact(String contact) {
        if (!isNotEmpty(contact)) return false;
        // Allow 10 digits, optionally prefixed with +91 or 0
        String cleaned = contact.trim().replaceAll("[\\s-]", "");
        return cleaned.matches("(\\+91)?0?\\d{10}");
    }

    /**
     * Validates an email address using a basic pattern.
     * 
     * @param email the email to validate
     * @return true if the email format is valid
     */
    public static boolean isValidEmail(String email) {
        if (!isNotEmpty(email)) return false;
        return email.trim().matches("[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}");
    }

    /**
     * Validates a username.
     * Must not be empty, and should contain only alphanumeric characters and underscores.
     * 
     * @param username the username to validate
     * @return true if the username is valid
     */
    public static boolean isValidUsername(String username) {
        if (!isNotEmpty(username)) return false;
        return username.trim().matches("[a-zA-Z0-9_]+");
    }

    /**
     * Validates a password.
     * Must not be empty and must be at least 4 characters long.
     * 
     * @param password the password to validate
     * @return true if the password is valid
     */
    public static boolean isValidPassword(String password) {
        return isNotEmpty(password) && password.length() >= 4;
    }

    /**
     * Returns a user-friendly validation error message for a visitor registration form.
     * Returns null if all fields are valid.
     * 
     * @param fullName    visitor's full name
     * @param contact     contact number
     * @param email       email address
     * @param address     address
     * @param purpose     purpose of visit
     * @param personToMeet person to meet
     * @return error message or null if valid
     */
    public static String validateVisitorForm(String fullName, String contact, String email,
                                              String address, String purpose, String personToMeet) {
        if (!isValidName(fullName)) {
            return "Please enter a valid full name (letters and spaces only).";
        }
        if (!isValidContact(contact)) {
            return "Please enter a valid 10-digit contact number.";
        }
        if (!isValidEmail(email)) {
            return "Please enter a valid email address.";
        }
        if (!isNotEmpty(address)) {
            return "Please enter the address.";
        }
        if (!isNotEmpty(purpose)) {
            return "Please enter the purpose of visit.";
        }
        if (!isNotEmpty(personToMeet)) {
            return "Please enter the person/employee to meet.";
        }
        return null; // All valid
    }

    /**
     * Returns a user-friendly validation error message for a user form.
     * Returns null if all fields are valid.
     * 
     * @param fullName full name
     * @param username username
     * @param password password
     * @param role     role
     * @return error message or null if valid
     */
    public static String validateUserForm(String fullName, String username, String password, String role) {
        if (!isValidName(fullName)) {
            return "Please enter a valid full name (letters and spaces only).";
        }
        if (!isValidUsername(username)) {
            return "Please enter a valid username (alphanumeric and underscores only).";
        }
        if (!isValidPassword(password)) {
            return "Password must be at least 4 characters long.";
        }
        if (!isNotEmpty(role)) {
            return "Please select a role.";
        }
        return null; // All valid
    }
}
