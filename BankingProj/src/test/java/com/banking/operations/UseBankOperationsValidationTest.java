package com.banking.operations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

class UseBankOperationsValidationTest {

    @Test
    void testBlankInputIsRejectedAndRetried() {
        UseBankOperations operations = new UseBankOperations(
                new Scanner("   \nValid Input\n"));

        assertEquals("Valid Input", operations.readRequiredString("Enter value: "));
    }

    @Test
    void testValidNameAndInvalidNamesAreRejected() {
        UseBankOperations operations = new UseBankOperations(
                new Scanner("John123\nJohn@Smith\nMary Jane\n"));

        assertEquals("Mary Jane", operations.readValidName());
    }

    @Test
    void testValidEmailAndInvalidEmailAreRejected() {
        UseBankOperations operations = new UseBankOperations(
                new Scanner("invalid-email\ncustomer@example.com\n"));

        assertEquals("customer@example.com", operations.readValidEmail());
    }

    @Test
    void testValidPhoneAndInvalidPhonesAreRejected() {
        UseBankOperations operations = new UseBankOperations(
                new Scanner("12345\n123-456-7890\n1234567890\n"));

        assertEquals("1234567890", operations.readValidPhone());
    }

    @Test
    void testPositiveIntegerRejectsTextZeroAndNegativeValues() {
        UseBankOperations operations = new UseBankOperations(
                new Scanner("abc\n0\n-10\n25\n"));

        assertEquals(25, operations.readPositiveInteger("Enter ID: ", "Customer ID"));
    }

    @Test
    void testPositiveLongRejectsTextAndNonPositiveValues() {
        UseBankOperations operations = new UseBankOperations(
                new Scanner("123abc\n0\n-1\n1000000000\n"));

        assertEquals(1000000000L,
                operations.readPositiveLong("Enter account: ", "Bank account number"));
    }

    @Test
    void testPositiveAmountAcceptsValidDecimal() {
        UseBankOperations operations = new UseBankOperations(
                new Scanner("125.50\n"));

        assertEquals(new BigDecimal("125.50"),
                operations.readPositiveAmount("Enter amount: "));
    }

    @Test
    void testPositiveAmountRejectsInvalidZeroAndTooLargeValues() {
        UseBankOperations operations = new UseBankOperations(
                new Scanner("abc\n0\n100000000.00\n99.99\n"));

        assertEquals(new BigDecimal("99.99"),
                operations.readPositiveAmount("Enter amount: "));
    }

    @Test
    void testPositiveAmountRejectsMoreThanTwoDecimalPlaces() {
        UseBankOperations operations = new UseBankOperations(
                new Scanner("12.345\n12.34\n"));

        assertEquals(new BigDecimal("12.34"),
                operations.readPositiveAmount("Enter amount: "));
    }

    @Test
    void testNonNegativeAmountAllowsZeroAndRejectsInvalidValues() {
        UseBankOperations operations = new UseBankOperations(
                new Scanner("-5\n0\n"));

        assertEquals(new BigDecimal("0"),
                operations.readNonNegativeAmount("Enter starting balance: "));
    }

    @Test
    void testNullScannerIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new UseBankOperations((Scanner) null));
    }
}
