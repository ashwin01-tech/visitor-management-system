package com.vms.dao;

import com.vms.database.DatabaseConnection;
import com.vms.model.Visitor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * VisitorDAO - Data Access Object for Visitor database operations.
 * 
 * This class handles all CRUD operations for the 'visitors' table.
 * It uses PreparedStatement for secure database queries and try-with-resources
 * for proper resource management.
 * 
 * JDBC Concepts: Connection, PreparedStatement, ResultSet, SQL operations.
 */
public class VisitorDAO {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    /**
     * Adds a new visitor record to the database.
     * 
     * @param visitor the Visitor object to add
     * @return true if the visitor was added successfully
     */
    public boolean addVisitor(Visitor visitor) {
        String sql = """
            INSERT INTO visitors (visitor_id, full_name, contact, email, address, purpose,
                                  person_to_meet, visit_date, check_in_time, check_out_time, status, created_date)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, visitor.getVisitorId());
            pstmt.setString(2, visitor.getFullName());
            pstmt.setString(3, visitor.getContact());
            pstmt.setString(4, visitor.getEmail());
            pstmt.setString(5, visitor.getAddress());
            pstmt.setString(6, visitor.getPurpose());
            pstmt.setString(7, visitor.getPersonToMeet());
            pstmt.setString(8, visitor.getVisitDate());
            pstmt.setString(9, visitor.getCheckInTime());
            pstmt.setString(10, visitor.getCheckOutTime());
            pstmt.setString(11, visitor.getStatus());
            pstmt.setString(12, visitor.getCreatedDate());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error adding visitor: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Retrieves a visitor by their unique visitor ID (e.g., VMS-0001).
     * 
     * @param visitorId the unique visitor ID
     * @return Visitor object or null if not found
     */
    public Visitor getVisitorByVisitorId(String visitorId) {
        String sql = "SELECT * FROM visitors WHERE visitor_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, visitorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToVisitor(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving visitor: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieves all visitors from the database.
     * 
     * @return list of all Visitor objects
     */
    public List<Visitor> getAllVisitors() {
        List<Visitor> visitors = new ArrayList<>();
        String sql = "SELECT * FROM visitors ORDER BY id DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                visitors.add(mapResultSetToVisitor(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving visitors: " + e.getMessage());
            e.printStackTrace();
        }
        return visitors;
    }

    /**
     * Retrieves visitors currently inside (status = "Checked-In").
     * 
     * @return list of currently checked-in visitors
     */
    public List<Visitor> getCurrentVisitors() {
        List<Visitor> visitors = new ArrayList<>();
        String sql = "SELECT * FROM visitors WHERE status = 'Checked-In' ORDER BY check_in_time DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                visitors.add(mapResultSetToVisitor(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving current visitors: " + e.getMessage());
            e.printStackTrace();
        }
        return visitors;
    }

    /**
     * Retrieves visitor history (all visitors who have checked out or completed visits).
     * 
     * @return list of visitors in history
     */
    public List<Visitor> getVisitorHistory() {
        List<Visitor> visitors = new ArrayList<>();
        String sql = "SELECT * FROM visitors ORDER BY visit_date DESC, id DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                visitors.add(mapResultSetToVisitor(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving visitor history: " + e.getMessage());
            e.printStackTrace();
        }
        return visitors;
    }

    /**
     * Searches visitors by keyword (searches across multiple fields).
     * 
     * @param keyword the search keyword
     * @return list of matching visitors
     */
    public List<Visitor> searchVisitors(String keyword) {
        List<Visitor> visitors = new ArrayList<>();
        String sql = """
            SELECT * FROM visitors
            WHERE visitor_id LIKE ? OR full_name LIKE ? OR contact LIKE ?
               OR purpose LIKE ? OR person_to_meet LIKE ? OR status LIKE ?
               OR visit_date LIKE ?
            ORDER BY id DESC
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword + "%";
            for (int i = 1; i <= 7; i++) {
                pstmt.setString(i, pattern);
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    visitors.add(mapResultSetToVisitor(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error searching visitors: " + e.getMessage());
            e.printStackTrace();
        }
        return visitors;
    }

    /**
     * Checks in a visitor - updates status to "Checked-In" and records check-in time.
     * 
     * @param visitorId the unique visitor ID
     * @return true if check-in was successful
     */
    public boolean checkInVisitor(String visitorId) {
        String sql = "UPDATE visitors SET status = 'Checked-In', check_in_time = ?, visit_date = ? WHERE visitor_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, LocalTime.now().format(TIME_FORMATTER));
            pstmt.setString(2, LocalDate.now().format(DATE_FORMATTER));
            pstmt.setString(3, visitorId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error checking in visitor: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Checks out a visitor - updates status to "Checked-Out" and records check-out time.
     * 
     * @param visitorId the unique visitor ID
     * @return true if check-out was successful
     */
    public boolean checkOutVisitor(String visitorId) {
        String sql = "UPDATE visitors SET status = 'Checked-Out', check_out_time = ? WHERE visitor_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, LocalTime.now().format(TIME_FORMATTER));
            pstmt.setString(2, visitorId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error checking out visitor: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Approves a visitor - updates status from "Pending" to "Approved".
     * 
     * @param visitorId the unique visitor ID
     * @return true if approval was successful
     */
    public boolean approveVisitor(String visitorId) {
        String sql = "UPDATE visitors SET status = 'Approved' WHERE visitor_id = ? AND status = 'Pending'";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, visitorId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error approving visitor: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Rejects a visitor - updates status to "Rejected".
     * 
     * @param visitorId the unique visitor ID
     * @return true if rejection was successful
     */
    public boolean rejectVisitor(String visitorId) {
        String sql = "UPDATE visitors SET status = 'Rejected' WHERE visitor_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, visitorId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error rejecting visitor: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Updates an existing visitor record.
     * 
     * @param visitor the Visitor object with updated fields
     * @return true if the update was successful
     */
    public boolean updateVisitor(Visitor visitor) {
        String sql = """
            UPDATE visitors SET full_name = ?, contact = ?, email = ?, address = ?,
                                purpose = ?, person_to_meet = ?, status = ?
            WHERE visitor_id = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, visitor.getFullName());
            pstmt.setString(2, visitor.getContact());
            pstmt.setString(3, visitor.getEmail());
            pstmt.setString(4, visitor.getAddress());
            pstmt.setString(5, visitor.getPurpose());
            pstmt.setString(6, visitor.getPersonToMeet());
            pstmt.setString(7, visitor.getStatus());
            pstmt.setString(8, visitor.getVisitorId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error updating visitor: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Deletes a visitor record by visitor ID.
     * 
     * @param visitorId the unique visitor ID
     * @return true if deletion was successful
     */
    public boolean deleteVisitor(String visitorId) {
        String sql = "DELETE FROM visitors WHERE visitor_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, visitorId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting visitor: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // ==================== Statistics Methods ====================

    /**
     * Gets the total number of visitors in the system.
     */
    public int getTotalVisitors() {
        return getCount("SELECT COUNT(*) FROM visitors");
    }

    /**
     * Gets the number of visitors registered today.
     */
    public int getTodayVisitors() {
        String today = LocalDate.now().format(DATE_FORMATTER);
        return getCountWithParam("SELECT COUNT(*) FROM visitors WHERE visit_date = ?", today);
    }

    /**
     * Gets the number of visitors currently inside (Checked-In).
     */
    public int getCurrentVisitorCount() {
        return getCount("SELECT COUNT(*) FROM visitors WHERE status = 'Checked-In'");
    }

    /**
     * Gets the number of visitors who checked out today.
     */
    public int getCheckedOutToday() {
        String today = LocalDate.now().format(DATE_FORMATTER);
        return getCountWithParam(
            "SELECT COUNT(*) FROM visitors WHERE status = 'Checked-Out' AND visit_date = ?", today);
    }

    /**
     * Gets the number of pending visitor registrations.
     */
    public int getPendingVisitors() {
        return getCount("SELECT COUNT(*) FROM visitors WHERE status = 'Pending'");
    }

    /**
     * Gets the total number of completed visits (Checked-Out).
     */
    public int getCompletedVisits() {
        return getCount("SELECT COUNT(*) FROM visitors WHERE status = 'Checked-Out'");
    }

    // ==================== Helper Methods ====================

    /**
     * Executes a COUNT query and returns the result.
     */
    private int getCount(String sql) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error executing count query: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Executes a COUNT query with one parameter and returns the result.
     */
    private int getCountWithParam(String sql, String param) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, param);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error executing count query: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Maps a ResultSet row to a Visitor object.
     * 
     * @param rs the ResultSet positioned at a valid row
     * @return Visitor object
     * @throws SQLException if a database access error occurs
     */
    private Visitor mapResultSetToVisitor(ResultSet rs) throws SQLException {
        return new Visitor(
            rs.getInt("id"),
            rs.getString("visitor_id"),
            rs.getString("full_name"),
            rs.getString("contact"),
            rs.getString("email"),
            rs.getString("address"),
            rs.getString("purpose"),
            rs.getString("person_to_meet"),
            rs.getString("visit_date"),
            rs.getString("check_in_time"),
            rs.getString("check_out_time"),
            rs.getString("status"),
            rs.getString("created_date")
        );
    }
}
