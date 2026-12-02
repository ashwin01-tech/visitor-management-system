package com.vms.model;

/**
 * Visitor Class - Demonstrates ENCAPSULATION in OOP.
 * 
 * This class represents a visitor entity in the system.
 * All fields are private (ENCAPSULATION) and accessed through public getters/setters.
 * 
 * OOP Concepts:
 * - ENCAPSULATION: Private fields protect data. Public methods control access.
 * - The class follows the JavaBean convention with getters and setters.
 */
public class Visitor {

    // ==================== Encapsulated Private Fields ====================
    private int id;                // Database auto-increment ID
    private String visitorId;      // Unique visitor ID (e.g., VMS-0001)
    private String fullName;       // Visitor's full name
    private String contact;        // Contact number
    private String email;          // Email address
    private String address;        // Physical address
    private String purpose;        // Purpose of visit
    private String personToMeet;   // Person/employee to meet
    private String visitDate;      // Date of visit
    private String checkInTime;    // Check-in timestamp
    private String checkOutTime;   // Check-out timestamp
    private String status;         // Current status (Pending, Approved, Checked-In, Checked-Out, Rejected)
    private String createdDate;    // Record creation date

    /**
     * Default constructor.
     */
    public Visitor() {
    }

    /**
     * Constructor for creating a new visitor registration.
     * Used when a receptionist registers a new visitor.
     */
    public Visitor(String fullName, String contact, String email, String address,
                   String purpose, String personToMeet) {
        this.fullName = fullName;
        this.contact = contact;
        this.email = email;
        this.address = address;
        this.purpose = purpose;
        this.personToMeet = personToMeet;
        this.status = "Pending";
    }

    /**
     * Full constructor for loading a visitor from the database.
     */
    public Visitor(int id, String visitorId, String fullName, String contact, String email,
                   String address, String purpose, String personToMeet, String visitDate,
                   String checkInTime, String checkOutTime, String status, String createdDate) {
        this.id = id;
        this.visitorId = visitorId;
        this.fullName = fullName;
        this.contact = contact;
        this.email = email;
        this.address = address;
        this.purpose = purpose;
        this.personToMeet = personToMeet;
        this.visitDate = visitDate;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
        this.status = status;
        this.createdDate = createdDate;
    }

    // ==================== Encapsulated Getters and Setters ====================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(String visitorId) {
        this.visitorId = visitorId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getPersonToMeet() {
        return personToMeet;
    }

    public void setPersonToMeet(String personToMeet) {
        this.personToMeet = personToMeet;
    }

    public String getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(String visitDate) {
        this.visitDate = visitDate;
    }

    public String getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(String checkInTime) {
        this.checkInTime = checkInTime;
    }

    public String getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(String checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    // ==================== Utility Methods ====================

    /**
     * Checks if the visitor is currently checked in.
     * 
     * @return true if status is "Checked-In"
     */
    public boolean isCheckedIn() {
        return "Checked-In".equals(this.status);
    }

    /**
     * Checks if the visitor has already checked out.
     * 
     * @return true if status is "Checked-Out"
     */
    public boolean isCheckedOut() {
        return "Checked-Out".equals(this.status);
    }

    /**
     * Checks if the visitor registration is pending.
     * 
     * @return true if status is "Pending"
     */
    public boolean isPending() {
        return "Pending".equals(this.status);
    }

    /**
     * Checks if the visitor is approved.
     * 
     * @return true if status is "Approved"
     */
    public boolean isApproved() {
        return "Approved".equals(this.status);
    }

    /**
     * Demonstrates POLYMORPHISM - overriding Object's toString method.
     */
    @Override
    public String toString() {
        return String.format("Visitor[visitorId='%s', name='%s', status='%s', purpose='%s']",
                visitorId, fullName, status, purpose);
    }
}
