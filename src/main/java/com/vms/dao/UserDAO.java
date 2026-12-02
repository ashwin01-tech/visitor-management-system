package com.vms.dao;

import com.vms.database.DatabaseConnection;
import com.vms.model.Admin;
import com.vms.model.Receptionist;
import com.vms.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * UserDAO - Data Access Object for User database operations.
 * 
 * This class handles all CRUD (Create, Read, Update, Delete) operations
 * for the 'users' table. It uses PreparedStatement for secure database queries.
 * 
 * Design Pattern: DAO Pattern separates database logic from business logic.
 * JDBC Concepts: PreparedStatement, ResultSet, try-with-resources.
 */
public class UserDAO {

    /**
     * Authenticates a user by checking username and password against the database.
     * Returns the appropriate User subclass (Admin or Receptionist) based on role.
     * 
     * Demonstrates POLYMORPHISM - returns different concrete types through the User reference.
     * 
     * @param username the username to authenticate
     * @param password the password to verify
     * @return User object if authentication succeeds, null otherwise
     */
    public User authenticate(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Authentication error: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieves all users from the database.
     * 
     * @return list of all User objects
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving users: " + e.getMessage());
            e.printStackTrace();
        }
        return users;
    }

    /**
     * Retrieves a user by their ID.
     * 
     * @param id the user's database ID
     * @return User object or null if not found
     */
    public User getUserById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving user: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Adds a new user to the database.
     * 
     * @param fullName the user's full name
     * @param username the username (must be unique)
     * @param password the password
     * @param role     the role (ADMIN or RECEPTIONIST)
     * @return true if the user was added successfully
     */
    public boolean addUser(String fullName, String username, String password, String role) {
        String sql = "INSERT INTO users (full_name, username, password, role) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, fullName);
            pstmt.setString(2, username);
            pstmt.setString(3, password);
            pstmt.setString(4, role);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error adding user: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Updates an existing user's information.
     * 
     * @param id       the user's database ID
     * @param fullName the updated full name
     * @param username the updated username
     * @param password the updated password
     * @param role     the updated role
     * @return true if the user was updated successfully
     */
    public boolean updateUser(int id, String fullName, String username, String password, String role) {
        String sql = "UPDATE users SET full_name = ?, username = ?, password = ?, role = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, fullName);
            pstmt.setString(2, username);
            pstmt.setString(3, password);
            pstmt.setString(4, role);
            pstmt.setInt(5, id);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error updating user: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Deletes a user from the database by their ID.
     * 
     * @param id the user's database ID
     * @return true if the user was deleted successfully
     */
    public boolean deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting user: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Checks if a username already exists in the database.
     * 
     * @param username the username to check
     * @return true if the username exists
     */
    public boolean usernameExists(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error checking username: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Checks if a username exists for a different user (for update validation).
     * 
     * @param username  the username to check
     * @param excludeId the ID of the user being updated (to exclude from check)
     * @return true if the username exists for another user
     */
    public boolean usernameExistsForOther(String username, int excludeId) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ? AND id != ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setInt(2, excludeId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error checking username: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Maps a ResultSet row to the appropriate User subclass.
     * Demonstrates POLYMORPHISM - creates different types based on role.
     * 
     * @param rs the ResultSet positioned at a valid row
     * @return User object (Admin or Receptionist)
     * @throws SQLException if a database access error occurs
     */
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String username = rs.getString("username");
        String password = rs.getString("password");
        String role = rs.getString("role");
        String fullName = rs.getString("full_name");

        // Polymorphism - create the appropriate subclass based on role
        if ("ADMIN".equalsIgnoreCase(role)) {
            return new Admin(id, username, password, fullName);
        } else {
            return new Receptionist(id, username, password, fullName);
        }
    }
}
