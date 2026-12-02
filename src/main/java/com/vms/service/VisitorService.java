package com.vms.service;

import com.vms.dao.VisitorDAO;
import com.vms.model.Visitor;
import com.vms.util.IDGenerator;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * VisitorService - Service layer for visitor business logic.
 * 
 * This class provides business-level operations for managing visitors.
 * It delegates data access to the VisitorDAO and adds validation/business rules.
 * 
 * Design Pattern: Service Layer - contains business logic between UI and DAO.
 */
public class VisitorService {

    private final VisitorDAO visitorDAO;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Constructor - initializes the VisitorDAO dependency.
     */
    public VisitorService() {
        this.visitorDAO = new VisitorDAO();
    }

    /**
     * Registers a new visitor in the system.
     * Generates a unique Visitor ID, sets the status to "Pending",
     * and records the current date.
     * 
     * @param visitor the Visitor object to register
     * @return the generated Visitor ID, or null if registration failed
     */
    public String registerVisitor(Visitor visitor) {
        // Generate unique visitor ID
        String visitorId = IDGenerator.generateNextVisitorId();
        visitor.setVisitorId(visitorId);
        visitor.setStatus("Pending");
        visitor.setVisitDate(LocalDate.now().format(DATE_FORMATTER));
        visitor.setCreatedDate(LocalDate.now().format(DATE_FORMATTER));

        if (visitorDAO.addVisitor(visitor)) {
            return visitorId;
        }
        return null;
    }

    /**
     * Retrieves a visitor by their unique Visitor ID.
     * 
     * @param visitorId the visitor ID (e.g., VMS-0001)
     * @return the Visitor object or null
     */
    public Visitor getVisitor(String visitorId) {
        return visitorDAO.getVisitorByVisitorId(visitorId);
    }

    /**
     * Checks in a visitor. Validates that the visitor exists and is in a valid state.
     * 
     * @param visitorId the visitor ID
     * @return a result message indicating success or the reason for failure
     */
    public String checkInVisitor(String visitorId) {
        Visitor visitor = visitorDAO.getVisitorByVisitorId(visitorId);
        if (visitor == null) {
            return "Visitor not found. Please check the Visitor ID.";
        }
        if (visitor.isCheckedIn()) {
            return "Visitor is already checked in.";
        }
        if (visitor.isCheckedOut()) {
            return "Visitor has already checked out. Cannot check in again.";
        }
        if ("Rejected".equals(visitor.getStatus())) {
            return "Visitor registration was rejected. Cannot check in.";
        }

        // Valid states for check-in: Pending or Approved
        if (visitorDAO.checkInVisitor(visitorId)) {
            return "SUCCESS";
        }
        return "Failed to check in visitor. Please try again.";
    }

    /**
     * Checks out a visitor. Validates that the visitor is currently checked in.
     * 
     * @param visitorId the visitor ID
     * @return a result message indicating success or the reason for failure
     */
    public String checkOutVisitor(String visitorId) {
        Visitor visitor = visitorDAO.getVisitorByVisitorId(visitorId);
        if (visitor == null) {
            return "Visitor not found. Please check the Visitor ID.";
        }
        if (!visitor.isCheckedIn()) {
            return "Visitor is not currently checked in. Status: " + visitor.getStatus();
        }

        if (visitorDAO.checkOutVisitor(visitorId)) {
            return "SUCCESS";
        }
        return "Failed to check out visitor. Please try again.";
    }

    /**
     * Approves a visitor registration.
     */
    public boolean approveVisitor(String visitorId) {
        return visitorDAO.approveVisitor(visitorId);
    }

    /**
     * Rejects a visitor registration.
     */
    public boolean rejectVisitor(String visitorId) {
        return visitorDAO.rejectVisitor(visitorId);
    }

    /**
     * Retrieves all visitors.
     */
    public List<Visitor> getAllVisitors() {
        return visitorDAO.getAllVisitors();
    }

    /**
     * Retrieves currently checked-in visitors.
     */
    public List<Visitor> getCurrentVisitors() {
        return visitorDAO.getCurrentVisitors();
    }

    /**
     * Retrieves visitor history.
     */
    public List<Visitor> getVisitorHistory() {
        return visitorDAO.getVisitorHistory();
    }

    /**
     * Searches visitors by keyword.
     */
    public List<Visitor> searchVisitors(String keyword) {
        return visitorDAO.searchVisitors(keyword);
    }

    /**
     * Updates a visitor record.
     */
    public boolean updateVisitor(Visitor visitor) {
        return visitorDAO.updateVisitor(visitor);
    }

    /**
     * Deletes a visitor record.
     */
    public boolean deleteVisitor(String visitorId) {
        return visitorDAO.deleteVisitor(visitorId);
    }

    // ==================== Statistics ====================

    public int getTotalVisitors() {
        return visitorDAO.getTotalVisitors();
    }

    public int getTodayVisitors() {
        return visitorDAO.getTodayVisitors();
    }

    public int getCurrentVisitorCount() {
        return visitorDAO.getCurrentVisitorCount();
    }

    public int getCheckedOutToday() {
        return visitorDAO.getCheckedOutToday();
    }

    public int getPendingVisitors() {
        return visitorDAO.getPendingVisitors();
    }

    public int getCompletedVisits() {
        return visitorDAO.getCompletedVisits();
    }

    // ==================== Export ====================

    /**
     * Exports visitor data to a CSV file.
     * 
     * @param visitors the list of visitors to export
     * @param filePath the output file path
     * @return true if export was successful
     */
    public boolean exportToCSV(List<Visitor> visitors, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            // Write CSV header
            writer.write("Visitor ID,Full Name,Contact,Email,Address,Purpose,Person to Meet,"
                        + "Visit Date,Check-In Time,Check-Out Time,Status\n");

            // Write each visitor record
            for (Visitor v : visitors) {
                writer.write(String.format("\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\","
                            + "\"%s\",\"%s\",\"%s\",\"%s\"\n",
                    safe(v.getVisitorId()),
                    safe(v.getFullName()),
                    safe(v.getContact()),
                    safe(v.getEmail()),
                    safe(v.getAddress()),
                    safe(v.getPurpose()),
                    safe(v.getPersonToMeet()),
                    safe(v.getVisitDate()),
                    safe(v.getCheckInTime()),
                    safe(v.getCheckOutTime()),
                    safe(v.getStatus())
                ));
            }

            return true;

        } catch (IOException e) {
            System.err.println("Error exporting to CSV: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Returns a safe string value for CSV output (replaces null with empty string).
     */
    private String safe(String value) {
        return value != null ? value.replace("\"", "\"\"") : "";
    }
}
