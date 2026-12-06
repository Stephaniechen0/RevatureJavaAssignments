package com.banking;

import static org.junit.jupiter.api.Assertions.*;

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
import com.banking.exception.NotFoundException;
import com.banking.model.Transaction;

class BankingOperationsTest {

    private DatabaseDAO dao;

    private int customerId;
    private long savingsAccount;
    private long currentAccount;

    @BeforeEach
    void setUp() throws SQLException {

        dao = new DatabaseDAO();

        // Create a test customer
        customerId = dao.addCustomer(
                "Test Customer",
                "test" + UUID.randomUUID() + "@email.com",
                "1234567890"
        );

        // Create test accounts
        savingsAccount = dao.addAccount(customerId, "SAVINGS", 500.00);
        currentAccount = dao.addAccount(customerId, "CURRENT", 0.00);
    }

    @AfterEach
    void tearDown() throws SQLException {

        try (Connection conn = DBConnection.getConnection()) {

            // Delete transactions first because of foreign keys
            String deleteTransactions =
                    "DELETE FROM transactions WHERE account_number IN (?, ?)";

            try (PreparedStatement ps = conn.prepareStatement(deleteTransactions)) {
                ps.setLong(1, savingsAccount);
                ps.setLong(2, currentAccount);
                ps.executeUpdate();
            }

            // Delete accounts
            String deleteAccounts =
                    "DELETE FROM accounts WHERE account_number IN (?, ?)";

            try (PreparedStatement ps = conn.prepareStatement(deleteAccounts)) {
                ps.setLong(1, savingsAccount);
                ps.setLong(2, currentAccount);
                ps.executeUpdate();
            }

            // Delete customer
            String deleteCustomer =
                    "DELETE FROM customers WHERE customer_id = ?";

            try (PreparedStatement ps = conn.prepareStatement(deleteCustomer)) {
                ps.setInt(1, customerId);
                ps.executeUpdate();
            }
        }
    }

    // 1. Test customer creation

    @Test
    void testCustomerCreation() throws SQLException {

        assertTrue(customerId > 0);

        assertNotNull(dao.getCustomerById(customerId));

        assertEquals(
                customerId,
                dao.getCustomerById(customerId).getCust_id()
        );
    }

    // 2. Test automatic account number generation

    @Test
    void testAccountNumberGeneration() {

        assertTrue(savingsAccount > 0);
        assertTrue(currentAccount > 0);

        assertNotEquals(savingsAccount, currentAccount);
    }

    // 3. Test deposit

    @Test
    void testDepositMoney() throws SQLException {

        boolean success = dao.depositMoney(savingsAccount, 100.00);

        assertTrue(success);
        assertEquals(600.00, dao.checkBalance(savingsAccount), 0.001);
    }

    // 4. Test withdrawal

    @Test
    void testWithdrawMoney() throws SQLException, NotFoundException {

        boolean success = dao.withdrawMoney(savingsAccount, 100.00);

        assertTrue(success);
        assertEquals(400.00, dao.checkBalance(savingsAccount), 0.001);
    }

    // 5. Savings account cannot go below $100

    @Test
    void testSavingsMinimumBalance() throws SQLException, NotFoundException {

        boolean success = dao.withdrawMoney(savingsAccount, 401.00);

        assertFalse(success);

        // Balance should remain unchanged
        assertEquals(500.00, dao.checkBalance(savingsAccount), 0.001);
    }

    // 6. Current account cannot go below $0

    @Test
    void testCurrentMinimumBalance() throws SQLException, NotFoundException {

        boolean success = dao.withdrawMoney(currentAccount, 1.00);

        assertFalse(success);

        assertEquals(0.00, dao.checkBalance(currentAccount), 0.001);
    }

    // 7. Test invalid deposit amount

    @Test
    void testInvalidDeposit() {

        assertThrows(
                IllegalArgumentException.class,
                () -> dao.depositMoney(savingsAccount, -50.00)
        );
    }

    // 8. Test invalid withdrawal amount

    @Test
    void testInvalidWithdrawal() {

        assertThrows(
                IllegalArgumentException.class,
                () -> dao.withdrawMoney(savingsAccount, 0.00)
        );
    }

    // 9. Test successful fund transfer

    @Test
    void testFundTransfer() throws SQLException, NotFoundException {

        boolean success = dao.fundTransfer(
                savingsAccount,
                currentAccount,
                100.00
        );

        assertTrue(success);

        assertEquals(400.00, dao.checkBalance(savingsAccount), 0.001);
        assertEquals(100.00, dao.checkBalance(currentAccount), 0.001);
    }

    // 10. Test insufficient balance during transfer

    @Test
    void testInsufficientBalanceTransfer() throws SQLException, NotFoundException {

        boolean success = dao.fundTransfer(
                savingsAccount,
                currentAccount,
                401.00
        );

        assertFalse(success);

        assertEquals(500.00, dao.checkBalance(savingsAccount), 0.001);
        assertEquals(0.00, dao.checkBalance(currentAccount), 0.001);
    }

    // 11. Test transaction history

    @Test
    void testTransactionHistory() throws SQLException {

        dao.depositMoney(savingsAccount, 100.00);

        List<Transaction> transactions =
                dao.getTransactionsByAccount(savingsAccount);

        assertEquals(1, transactions.size());

        assertEquals("DEPOSIT", transactions.get(0).getTransType());
        assertEquals(100.00, transactions.get(0).getAmount(), 0.001);
    }

    // 12. Test nonexistent account

    @Test
    void testAccountNotFound() throws SQLException {

        assertEquals(-1.0, dao.checkBalance(9999999999L), 0.001);
    }
}
