package com.banking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.banking.database.DBConnection;
import com.banking.database.DatabaseDAO;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.NotFoundException;
import com.banking.model.BankAccount;
import com.banking.model.CurrentAccount;
import com.banking.model.Customer;
import com.banking.model.SavingsAccount;
import com.banking.model.Transaction;

class BankingOperationsTest {

    private DatabaseDAO dao;
    private int customerId;
    private SavingsAccount savingsAccount;
    private CurrentAccount currentAccount;

    @BeforeEach
    void setUp() throws SQLException {
        dao = new DatabaseDAO();

        Customer customer = new Customer(
                "Test Customer",
                "test" + UUID.randomUUID() + "@email.com",
                "1234567890");
        dao.addCustomer(customer);
        customerId = customer.getCust_id();

        savingsAccount = new SavingsAccount(0, customerId, new BigDecimal("500.00"));
        dao.addAccount(savingsAccount);

        currentAccount = new CurrentAccount(0, customerId, new BigDecimal("0.00"));
        dao.addAccount(currentAccount);
    }

    @AfterEach
    void tearDown() throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM transactions WHERE account_number IN (?, ?)")) {
                ps.setLong(1, savingsAccount.getAccountNumber());
                ps.setLong(2, currentAccount.getAccountNumber());
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM accounts WHERE account_number IN (?, ?)")) {
                ps.setLong(1, savingsAccount.getAccountNumber());
                ps.setLong(2, currentAccount.getAccountNumber());
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM customers WHERE customer_id = ?")) {
                ps.setInt(1, customerId);
                ps.executeUpdate();
            }
        }
    }

    @Test
    void testCustomerCreation() throws SQLException {
        assertTrue(customerId > 0);
        Customer lookup = new Customer(customerId, null, null, null);
        assertNotNull(dao.getCustomerById(lookup));
        assertEquals(customerId, dao.getCustomerById(lookup).getCust_id());
    }

    @Test
    void testAccountNumberGeneration() {
        assertTrue(savingsAccount.getAccountNumber() > 0);
        assertTrue(currentAccount.getAccountNumber() > 0);
        assertNotEquals(savingsAccount.getAccountNumber(), currentAccount.getAccountNumber());
    }

    @Test
    void testDepositAndBalance() throws SQLException {
        assertTrue(dao.depositMoney(savingsAccount, new BigDecimal("100.00")));
        assertEquals(new BigDecimal("600.00"), dao.checkBalance(savingsAccount));
    }

    @Test
    void testWithdrawAndBalance() throws SQLException, NotFoundException {
        assertTrue(dao.withdrawMoney(savingsAccount, new BigDecimal("100.00")));
        assertEquals(new BigDecimal("400.00"), dao.checkBalance(savingsAccount));
    }

    @Test
    void testSavingsMinimumBalance() throws SQLException, NotFoundException {
        assertThrows(InsufficientBalanceException.class,
                () -> dao.withdrawMoney(savingsAccount, new BigDecimal("401.00")));
        assertEquals(new BigDecimal("500.00"), dao.checkBalance(savingsAccount));
    }

    @Test
    void testCurrentMinimumBalance() throws SQLException, NotFoundException {
        assertThrows(InsufficientBalanceException.class,
                () -> dao.withdrawMoney(currentAccount, new BigDecimal("1.00")));
        assertEquals(new BigDecimal("0.00"), dao.checkBalance(currentAccount));
    }

    @Test
    void testSuccessfulTransfer() throws SQLException, NotFoundException {
        assertTrue(dao.fundTransfer(savingsAccount, currentAccount, new BigDecimal("100.00")));
        assertEquals(new BigDecimal("400.00"), dao.checkBalance(savingsAccount));
        assertEquals(new BigDecimal("100.00"), dao.checkBalance(currentAccount));
    }

    @Test
    void testInvalidTransferAmountAndAccounts() {
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(savingsAccount, currentAccount, BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(savingsAccount, savingsAccount, new BigDecimal("100.00")));
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(savingsAccount, currentAccount, null));
    }

    @Test
    void testTransactionHistory() throws SQLException {
        dao.depositMoney(savingsAccount, new BigDecimal("100.00"));

        List<Transaction> transactions = dao.getTransactionsByAccount(savingsAccount);

        assertEquals(1, transactions.size());
        assertEquals("DEPOSIT", transactions.get(0).getTransType());
        assertEquals(0, new BigDecimal("100.00").compareTo(transactions.get(0).getAmount()));
    }

    @Test
    void testTransactionRollbackOnInsufficientBalance() throws SQLException, NotFoundException {
        BigDecimal initialBalance = dao.checkBalance(savingsAccount);

        assertThrows(InsufficientBalanceException.class,
                () -> dao.fundTransfer(savingsAccount, currentAccount, new BigDecimal("600.00")));
        assertEquals(initialBalance, dao.checkBalance(savingsAccount));
        assertEquals(new BigDecimal("0.00"), dao.checkBalance(currentAccount));
    }

    @Test
    void testAccountNotFound() throws SQLException {
        BankAccount missing = new BankAccount(9999999999L);
        assertNull(dao.checkBalance(missing));
    }
}