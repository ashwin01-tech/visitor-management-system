package com.vms.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidationUtilTest {

    // ==================== isNotEmpty ====================

    @Test
    void isNotEmpty_returnsTrueForNonBlankText() {
        assertTrue(ValidationUtil.isNotEmpty("hello"));
        assertTrue(ValidationUtil.isNotEmpty("  hello  "));
    }

    @Test
    void isNotEmpty_returnsFalseForNullEmptyOrWhitespace() {
        assertFalse(ValidationUtil.isNotEmpty(null));
        assertFalse(ValidationUtil.isNotEmpty(""));
        assertFalse(ValidationUtil.isNotEmpty("   \t\n  "));
    }

    // ==================== isValidName ====================

    @Test
    void isValidName_acceptsLettersSpacesAndDots() {
        assertTrue(ValidationUtil.isValidName("Arun Kumar"));
        assertTrue(ValidationUtil.isValidName("K. Kumar"));
        assertTrue(ValidationUtil.isValidName("  Priya  "));
    }

    @Test
    void isValidName_rejectsNumbersSymbolsAndBlank() {
        assertFalse(ValidationUtil.isValidName("Arun123"));
        assertFalse(ValidationUtil.isValidName("John_Doe"));
        assertFalse(ValidationUtil.isValidName("John@Doe"));
        assertFalse(ValidationUtil.isValidName(""));
        assertFalse(ValidationUtil.isValidName("   "));
        assertFalse(ValidationUtil.isValidName(null));
    }

    // ==================== isValidContact ====================

    @Test
    void isValidContact_acceptsTenDigitsAndOptionalIndianPrefixes() {
        assertTrue(ValidationUtil.isValidContact("9876543210"));
        assertTrue(ValidationUtil.isValidContact("+919876543210"));
        assertTrue(ValidationUtil.isValidContact("09876543210"));
        assertTrue(ValidationUtil.isValidContact("+91 98765-43210"));
        assertTrue(ValidationUtil.isValidContact("98765 43210"));
    }

    @Test
    void isValidContact_rejectsInvalidLengthsLettersAndNull() {
        assertFalse(ValidationUtil.isValidContact("123456789"));      // 9 digits
        assertFalse(ValidationUtil.isValidContact("12345678901"));    // 11 digits without valid prefix
        assertFalse(ValidationUtil.isValidContact("98765abc10"));     // letters
        assertFalse(ValidationUtil.isValidContact("+19876543210"));   // non +91 prefix
        assertFalse(ValidationUtil.isValidContact(""));
        assertFalse(ValidationUtil.isValidContact(null));
    }

    // ==================== isValidEmail ====================

    @Test
    void isValidEmail_acceptsStandardFormats() {
        assertTrue(ValidationUtil.isValidEmail("user@example.com"));
        assertTrue(ValidationUtil.isValidEmail("first.last+tag@sub.domain.co"));
        assertTrue(ValidationUtil.isValidEmail("  user@example.in  "));
    }

    @Test
    void isValidEmail_rejectsMalformedAndBlankInputs() {
        assertFalse(ValidationUtil.isValidEmail("plainaddress"));
        assertFalse(ValidationUtil.isValidEmail("user@domain"));
        assertFalse(ValidationUtil.isValidEmail("user@domain.c"));    // 1-char TLD
        assertFalse(ValidationUtil.isValidEmail("@example.com"));
        assertFalse(ValidationUtil.isValidEmail("user@.com"));
        assertFalse(ValidationUtil.isValidEmail(""));
        assertFalse(ValidationUtil.isValidEmail(null));
    }

    // ==================== isValidUsername ====================

    @Test
    void isValidUsername_acceptsAlphanumericAndUnderscore() {
        assertTrue(ValidationUtil.isValidUsername("admin"));
        assertTrue(ValidationUtil.isValidUsername("desk_user_01"));
    }

    @Test
    void isValidUsername_rejectsSpacesHyphensSymbolsAndBlank() {
        assertFalse(ValidationUtil.isValidUsername("admin-1"));
        assertFalse(ValidationUtil.isValidUsername("admin user"));
        assertFalse(ValidationUtil.isValidUsername("admin@1"));
        assertFalse(ValidationUtil.isValidUsername(""));
        assertFalse(ValidationUtil.isValidUsername(null));
    }

    // ==================== isValidPassword ====================

    @Test
    void isValidPassword_acceptsFourOrMoreNonBlankCharacters() {
        assertTrue(ValidationUtil.isValidPassword("1234"));           // exact boundary = 4
        assertTrue(ValidationUtil.isValidPassword("admin123"));
    }

    @Test
    void isValidPassword_rejectsShortWhitespaceAndNull() {
        assertFalse(ValidationUtil.isValidPassword("123"));           // 3 chars
        assertFalse(ValidationUtil.isValidPassword("    "));          // 4 spaces (isNotEmpty trims)
        assertFalse(ValidationUtil.isValidPassword(""));
        assertFalse(ValidationUtil.isValidPassword(null));
    }

    // ==================== validateVisitorForm ====================

    @Test
    void validateVisitorForm_returnsNullWhenAllFieldsValid() {
        String result = ValidationUtil.validateVisitorForm(
                "Priya Sharma",
                "9876543211",
                "priya@example.com",
                "456 Anna Nagar",
                "Interview",
                "Ms. Kavitha"
        );
        assertNull(result);
    }

    @Test
    void validateVisitorForm_returnsExpectedErrorForEachInvalidField() {
        assertEquals(
                "Please enter a valid full name (letters and spaces only).",
                ValidationUtil.validateVisitorForm("Priya123", "9876543211", "priya@example.com", "Addr", "Meeting", "Host")
        );
        assertEquals(
                "Please enter a valid 10-digit contact number.",
                ValidationUtil.validateVisitorForm("Priya", "12345", "priya@example.com", "Addr", "Meeting", "Host")
        );
        assertEquals(
                "Please enter a valid email address.",
                ValidationUtil.validateVisitorForm("Priya", "9876543211", "bad-email", "Addr", "Meeting", "Host")
        );
        assertEquals(
                "Please enter the address.",
                ValidationUtil.validateVisitorForm("Priya", "9876543211", "priya@example.com", "   ", "Meeting", "Host")
        );
        assertEquals(
                "Please enter the purpose of visit.",
                ValidationUtil.validateVisitorForm("Priya", "9876543211", "priya@example.com", "Addr", "", "Host")
        );
        assertEquals(
                "Please enter the person/employee to meet.",
                ValidationUtil.validateVisitorForm("Priya", "9876543211", "priya@example.com", "Addr", "Meeting", null)
        );
    }

    // ==================== validateUserForm ====================

    @Test
    void validateUserForm_returnsNullWhenAllFieldsValid() {
        assertNull(ValidationUtil.validateUserForm("Ashwin M", "ashwin_01", "pass12", "ADMIN"));
    }

    @Test
    void validateUserForm_returnsExpectedErrorForEachInvalidField() {
        assertEquals(
                "Please enter a valid full name (letters and spaces only).",
                ValidationUtil.validateUserForm("123", "ashwin", "pass12", "ADMIN")
        );
        assertEquals(
                "Please enter a valid username (alphanumeric and underscores only).",
                ValidationUtil.validateUserForm("Ashwin", "ashwin-1", "pass12", "ADMIN")
        );
        assertEquals(
                "Password must be at least 4 characters long.",
                ValidationUtil.validateUserForm("Ashwin", "ashwin", "123", "ADMIN")
        );
        assertEquals(
                "Please select a role.",
                ValidationUtil.validateUserForm("Ashwin", "ashwin", "pass12", "")
        );
    }
}
