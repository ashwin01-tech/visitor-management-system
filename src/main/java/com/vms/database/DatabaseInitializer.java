package com.vms.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * DatabaseInitializer - Automatically creates database tables and inserts default data.
 * 
 * This class is responsible for:
 * 1. Creating the 'users' and 'visitors' tables if they don't exist.
 * 2. Inserting default admin and receptionist accounts.
 * 3. Inserting sample visitor data if the database is empty.
 * 
 * JDBC Concepts: Statement, PreparedStatement, DDL execution, DML execution.
 */
public class DatabaseInitializer {

    /**
     * Initializes the database by creating tables and inserting default data.
     * This method should be called at application startup.
     */
    public static void initialize() {
        createTables();
        insertDefaultUsers();
        insertSampleData();
        System.out.println("Database initialized successfully.");
    }

    /**
     * Creates the 'users' and 'visitors' tables if they do not already exist.
     * Uses CREATE TABLE IF NOT EXISTS to prevent errors on repeated runs.
     */
    private static void createTables() {
        String createUsersTable = """
            CREATE TABLE IF NOT EXISTS users (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT NOT NULL UNIQUE,
                password TEXT NOT NULL,
                role TEXT NOT NULL,
                full_name TEXT NOT NULL
            )
            """;

        String createVisitorsTable = """
            CREATE TABLE IF NOT EXISTS visitors (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                visitor_id TEXT NOT NULL UNIQUE,
                full_name TEXT NOT NULL,
                contact TEXT,
                email TEXT,
                address TEXT,
                purpose TEXT NOT NULL,
                person_to_meet TEXT NOT NULL,
                visit_date TEXT,
                check_in_time TEXT,
                check_out_time TEXT,
                status TEXT NOT NULL DEFAULT 'Pending',
                created_date TEXT
            )
            """;

        // Use try-with-resources to automatically close connection and statement
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(createUsersTable);
            stmt.execute(createVisitorsTable);
            System.out.println("Tables created successfully.");

        } catch (SQLException e) {
            System.err.println("Error creating tables: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Inserts default admin and receptionist accounts if they don't already exist.
     * Uses PreparedStatement to prevent SQL injection.
     */
    private static void insertDefaultUsers() {
        String checkUserSql = "SELECT COUNT(*) FROM users WHERE username = ?";
        String insertUserSql = "INSERT INTO users (username, password, role, full_name) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {

            // Insert default Admin account
            if (!userExists(conn, checkUserSql, "admin")) {
                try (PreparedStatement pstmt = conn.prepareStatement(insertUserSql)) {
                    pstmt.setString(1, "admin");
                    pstmt.setString(2, "admin123");
                    pstmt.setString(3, "ADMIN");
                    pstmt.setString(4, "System Administrator");
                    pstmt.executeUpdate();
                    System.out.println("Default admin account created.");
                }
            }

            // Insert default Receptionist account
            if (!userExists(conn, checkUserSql, "receptionist")) {
                try (PreparedStatement pstmt = conn.prepareStatement(insertUserSql)) {
                    pstmt.setString(1, "receptionist");
                    pstmt.setString(2, "reception123");
                    pstmt.setString(3, "RECEPTIONIST");
                    pstmt.setString(4, "Front Desk Receptionist");
                    pstmt.executeUpdate();
                    System.out.println("Default receptionist account created.");
                }
            }

        } catch (SQLException e) {
            System.err.println("Error inserting default users: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Checks if a user with the given username already exists in the database.
     */
    private static boolean userExists(Connection conn, String sql, String username) throws SQLException {
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    /**
     * Inserts sample visitor data if the visitors table is empty.
     * This provides test data for demonstration purposes.
     */
    private static void insertSampleData() {
        String countSql = "SELECT COUNT(*) FROM visitors";
        String insertSql = """
            INSERT INTO visitors (visitor_id, full_name, contact, email, address, purpose,
                                  person_to_meet, visit_date, check_in_time, check_out_time, status, created_date)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseConnection.getConnection()) {

            // Check if sample data already exists
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(countSql)) {
                if (rs.next() && rs.getInt(1) > 0) {
                    return; // Data already exists, skip insertion
                }
            }

            // Insert sample visitor records
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                // Sample Visitor 1 - Checked-Out
                pstmt.setString(1, "VMS-0001");
                pstmt.setString(2, "Arun Kumar");
                pstmt.setString(3, "9876543210");
                pstmt.setString(4, "arun.kumar@email.com");
                pstmt.setString(5, "123, MG Road, Bangalore");
                pstmt.setString(6, "Meeting");
                pstmt.setString(7, "Mr. Rajesh (Staff)");
                pstmt.setString(8, "2026-10-08");
                pstmt.setString(9, "09:00");
                pstmt.setString(10, "11:30");
                pstmt.setString(11, "Checked-Out");
                pstmt.setString(12, "2026-10-08");
                pstmt.executeUpdate();

                // Sample Visitor 2 - Checked-In (currently inside)
                pstmt.setString(1, "VMS-0002");
                pstmt.setString(2, "Priya Sharma");
                pstmt.setString(3, "9876543211");
                pstmt.setString(4, "priya.s@email.com");
                pstmt.setString(5, "456, Anna Nagar, Chennai");
                pstmt.setString(6, "Interview");
                pstmt.setString(7, "Ms. Kavitha (HR)");
                pstmt.setString(8, "2026-10-08");
                pstmt.setString(9, "10:15");
                pstmt.setString(10, null);
                pstmt.setString(11, "Checked-In");
                pstmt.setString(12, "2026-10-08");
                pstmt.executeUpdate();

                // Sample Visitor 3 - Pending
                pstmt.setString(1, "VMS-0003");
                pstmt.setString(2, "Karthik Menon");
                pstmt.setString(3, "9876543212");
                pstmt.setString(4, "karthik.m@email.com");
                pstmt.setString(5, "789, Jubilee Hills, Hyderabad");
                pstmt.setString(6, "Delivery");
                pstmt.setString(7, "Reception Desk");
                pstmt.setString(8, "2026-10-08");
                pstmt.setString(9, null);
                pstmt.setString(10, null);
                pstmt.setString(11, "Pending");
                pstmt.setString(12, "2026-10-08");
                pstmt.executeUpdate();

                System.out.println("Sample visitor data inserted. (This is sample data for demonstration)");
            }

        } catch (SQLException e) {
            System.err.println("Error inserting sample data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
