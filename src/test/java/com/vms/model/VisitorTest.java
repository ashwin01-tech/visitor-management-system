package com.vms.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VisitorTest {

    @Test
    void defaultConstructor_initializesWithNullStatusAndSafeStatusHelpers() {
        Visitor visitor = new Visitor();

        assertEquals(0, visitor.getId());
        assertNull(visitor.getStatus());
        assertFalse(visitor.isPending());
        assertFalse(visitor.isApproved());
        assertFalse(visitor.isCheckedIn());
        assertFalse(visitor.isCheckedOut());
    }

    @Test
    void registrationConstructor_setsFieldsAndDefaultsStatusToPending() {
        Visitor visitor = new Visitor(
                "Arun Kumar",
                "9876543210",
                "arun@example.com",
                "123 MG Road",
                "Meeting",
                "Mr. Rajesh"
        );

        assertEquals("Arun Kumar", visitor.getFullName());
        assertEquals("9876543210", visitor.getContact());
        assertEquals("arun@example.com", visitor.getEmail());
        assertEquals("123 MG Road", visitor.getAddress());
        assertEquals("Meeting", visitor.getPurpose());
        assertEquals("Mr. Rajesh", visitor.getPersonToMeet());
        assertEquals("Pending", visitor.getStatus());
        assertTrue(visitor.isPending());
        assertFalse(visitor.isApproved());
        assertFalse(visitor.isCheckedIn());
        assertFalse(visitor.isCheckedOut());
    }

    @Test
    void fullConstructor_setsAllDatabaseFields() {
        Visitor visitor = new Visitor(
                7,
                "VMS-0007",
                "Priya Sharma",
                "9876543211",
                "priya@example.com",
                "456 Anna Nagar",
                "Interview",
                "Ms. Kavitha",
                "2026-10-08",
                "10:15",
                "11:45",
                "Checked-Out",
                "2026-10-08"
        );

        assertEquals(7, visitor.getId());
        assertEquals("VMS-0007", visitor.getVisitorId());
        assertEquals("Priya Sharma", visitor.getFullName());
        assertEquals("2026-10-08", visitor.getVisitDate());
        assertEquals("10:15", visitor.getCheckInTime());
        assertEquals("11:45", visitor.getCheckOutTime());
        assertEquals("Checked-Out", visitor.getStatus());
        assertEquals("2026-10-08", visitor.getCreatedDate());
        assertTrue(visitor.isCheckedOut());
    }

    @Test
    void statusHelperMethods_reflectExactStatusTransitions() {
        Visitor visitor = new Visitor();

        visitor.setStatus("Pending");
        assertTrue(visitor.isPending());
        assertFalse(visitor.isApproved() || visitor.isCheckedIn() || visitor.isCheckedOut());

        visitor.setStatus("Approved");
        assertTrue(visitor.isApproved());
        assertFalse(visitor.isPending() || visitor.isCheckedIn() || visitor.isCheckedOut());

        visitor.setStatus("Checked-In");
        assertTrue(visitor.isCheckedIn());
        assertFalse(visitor.isPending() || visitor.isApproved() || visitor.isCheckedOut());

        visitor.setStatus("Checked-Out");
        assertTrue(visitor.isCheckedOut());
        assertFalse(visitor.isPending() || visitor.isApproved() || visitor.isCheckedIn());

        visitor.setStatus("Rejected");
        assertFalse(visitor.isPending());
        assertFalse(visitor.isApproved());
        assertFalse(visitor.isCheckedIn());
        assertFalse(visitor.isCheckedOut());

        // Exact case match is expected by Visitor status helpers
        visitor.setStatus("checked-in");
        assertFalse(visitor.isCheckedIn());
    }

    @Test
    void toString_returnsFormattedSummary() {
        Visitor visitor = new Visitor("Karthik Menon", "9876543212", "k@example.com", "Addr", "Delivery", "Reception");
        visitor.setVisitorId("VMS-0003");

        assertEquals(
                "Visitor[visitorId='VMS-0003', name='Karthik Menon', status='Pending', purpose='Delivery']",
                visitor.toString()
        );
    }
}
