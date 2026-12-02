package com.vms.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseConnection - Manages SQLite database connections using JDBC.
 * 
 * This class provides a centralized method for obtaining database connections.
 * It uses the SQLite JDBC driver to connect to the local database file.
 * 
 * JDBC Concept: DriverManager.getConnection() establishes a connection to the database.
 */
public class DatabaseConnection {

    // Database file name - stored in the project root directory
    private static final String DB_URL = "jdbc:sqlite:visitor_management.db";

    /**
     * Returns a new database connection.
     * 
     * Each call creates a fresh connection. Callers should close the connection
     * after use, preferably using try-with-resources.
     * 
     * @return a Connection object to the SQLite database
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    /**
     * Tests the database connection.
     * 
     * @return true if connection is successful, false otherwise
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Database connection test failed: " + e.getMessage());
            return false;
        }
    }
}
