package com.banking.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.math.BigDecimal;
import java.sql.Timestamp;

import org.junit.jupiter.api.Test;

class BankModelTest {

    @Test
    void testCustomerGettersAndSetters() {
        Customer customer = new Customer("Alice", "alice@test.com", "1234567890");
        customer.setCust_id(42);
        customer.setName("Alice Smith");
        customer.setEmail("alice.smith@test.com");
        customer.setPhone("9876543210");

        assertEquals(42, customer.getCust_id());
        assertEquals("Alice Smith", customer.getName());
        assertEquals("alice.smith@test.com", customer.getEmail());
        assertEquals("9876543210", customer.getPhone());
    }

    @Test
    void testBankAccountGettersAndSetters() {
        BankAccount account = new BankAccount(1001L);
        account.setCust_id(7);
        account.setAcct_num(2002L);
        account.setAcct_type("SAVINGS");
        account.setBalance(new BigDecimal("500.00"));

        assertEquals(7, account.getCust_id());
        assertEquals(2002L, account.getAcct_num());
        assertEquals(2002L, account.getAccountNumber());
        assertEquals(7, account.getCustomerId());
        assertEquals("SAVINGS", account.getAcct_type());
        assertEquals("SAVINGS", account.getAccountType());
        assertEquals(new BigDecimal("500.00"), account.getBalance());
    }

    @Test
    void testAccountSubtypes() {
        SavingsAccount savings = new SavingsAccount(11L, 3, new BigDecimal("100.00"));
        CurrentAccount current = new CurrentAccount(12L, 3, new BigDecimal("0.00"));

        assertEquals("SAVINGS", savings.getAccountType());
        assertEquals("CURRENT", current.getAccountType());
        assertEquals(11L, savings.getAccountNumber());
        assertEquals(12L, current.getAccountNumber());
    }

    @Test
    void testTransactionGettersAndToString() {
        Timestamp date = Timestamp.valueOf("2026-12-16 10:30:00");
        Transaction transaction = new Transaction(
                5, 1001L, "DEPOSIT", new BigDecimal("125.50"), date, "reference-123");

        assertEquals(5, transaction.getTransID());
        assertEquals(1001L, transaction.getAccountNumber());
        assertEquals("DEPOSIT", transaction.getTransType());
        assertEquals(new BigDecimal("125.50"), transaction.getAmount());
        assertEquals(date, transaction.getTransactionDate());
        assertEquals("reference-123", transaction.getTransactionReference());
        assertEquals(true, transaction.toString().contains("Reference: reference-123"));

        Transaction noReference = new Transaction(6, 1001L, "WITHDRAW",
                new BigDecimal("25.00"), date);
        assertNull(noReference.getTransactionReference());
        assertEquals(false, noReference.toString().contains("Reference:"));
    }
}
