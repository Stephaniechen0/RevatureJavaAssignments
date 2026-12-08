package com.banking;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import com.banking.database.DBConnection;
import com.banking.database.DatabaseDTO;
import com.banking.exception.NotFoundException;
import com.banking.model.Transaction;

class BankingOperationsTest {

    private DatabaseDTO dao;

    private int customerId;
    private long savingsAccount;
    private long currentAccount;

    @BeforeEach
    void setUp() throws SQLException {

        dao = new DatabaseDTO();

        // Create a test customer
        customerId = dao.addCustomer(
                "Test Customer",
                "test" + UUID.randomUUID() + "@email.com",
                "1234567890"
        );

        // Create test accounts
        savingsAccount = dao.addAccount(customerId, "SAVINGS", new BigDecimal("500.00"));
        currentAccount = dao.addAccount(customerId, "CURRENT", new BigDecimal("0.00"));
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

        boolean success = dao.depositMoney(savingsAccount, new BigDecimal("100.00"));

        assertTrue(success);
        assertEquals(new BigDecimal("600.00"), dao.checkBalance(savingsAccount));
    }

    // 4. Test withdrawal

    @Test
    void testWithdrawMoney() throws SQLException, NotFoundException {

        boolean success = dao.withdrawMoney(savingsAccount, new BigDecimal("100.00"));

        assertTrue(success);
        assertEquals(new BigDecimal("400.00"), dao.checkBalance(savingsAccount));
    }

    // 5. Savings account cannot go below $100

    @Test
    void testSavingsMinimumBalance() throws SQLException, NotFoundException {

        boolean success = dao.withdrawMoney(savingsAccount, new BigDecimal("401.00"));

        assertFalse(success);

        // Balance should remain unchanged
        assertEquals(new BigDecimal("500.00"), dao.checkBalance(savingsAccount));
    }

    // 6. Current account cannot go below $0

    @Test
    void testCurrentMinimumBalance() throws SQLException, NotFoundException {

        boolean success = dao.withdrawMoney(currentAccount, new BigDecimal("1.00"));

        assertFalse(success);

        assertEquals(new BigDecimal("0.00"), dao.checkBalance(currentAccount));
    }

    // 7. Test invalid deposit amount

    @Test
    void testInvalidDeposit() {

        assertThrows(
                IllegalArgumentException.class,
                () -> dao.depositMoney(savingsAccount, new BigDecimal("-50.00"))
        );
    }

    // 8. Test invalid withdrawal amount

    @Test
    void testInvalidWithdrawal() {

        assertThrows(
                IllegalArgumentException.class,
                () -> dao.withdrawMoney(savingsAccount, BigDecimal.ZERO)
        );
    }

    // 9. Test successful fund transfer

    @Test
    void testFundTransfer() throws SQLException, NotFoundException {

        boolean success = dao.fundTransfer(
                savingsAccount,
                currentAccount,
                new BigDecimal("100.00")
        );

        assertTrue(success);

        assertEquals(new BigDecimal("400.00"), dao.checkBalance(savingsAccount));
        assertEquals(new BigDecimal("100.00"), dao.checkBalance(currentAccount));
    }

    // 10. Test insufficient balance during transfer

    @Test
    void testInsufficientBalanceTransfer() throws SQLException, NotFoundException {

        boolean success = dao.fundTransfer(
                savingsAccount,
                currentAccount,
                new BigDecimal("401.00")
        );

        assertFalse(success);

        assertEquals(new BigDecimal("500.00"), dao.checkBalance(savingsAccount));
        assertEquals(new BigDecimal("0.00"), dao.checkBalance(currentAccount));
    }

    // 11. Test transaction history

    @Test
    void testTransactionHistory() throws SQLException {

        dao.depositMoney(savingsAccount, new BigDecimal("100.00"));

        List<Transaction> transactions =
                dao.getTransactionsByAccount(savingsAccount);

        assertEquals(1, transactions.size());

        assertEquals("DEPOSIT", transactions.get(0).getTransType());
        assertEquals(0, new BigDecimal("100.00")
                .compareTo(transactions.get(0).getAmount()));
    }

    // 12. Test nonexistent account

    @Test
    void testAccountNotFound() throws SQLException {

        assertNull(dao.checkBalance(9999999999L));
    }

    // 13. Test concurrent deposits

    @Test
    void testConcurrentDeposits() throws Exception {

        AtomicInteger successCount = new AtomicInteger(0);
        CountDownLatch latch = new CountDownLatch(10);

        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 10; i++) {
            executor.submit(() -> {
                try {
                    boolean success = dao.depositMoney(savingsAccount, new BigDecimal("10.00"));
                    if (success) successCount.incrementAndGet();
                } catch (SQLException e) {
                    fail(e);
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await(10, TimeUnit.SECONDS);
        executor.shutdown();

        assertEquals(10, successCount.get());
        assertEquals(new BigDecimal("600.00"), dao.checkBalance(savingsAccount));
    }

    // 14. Test concurrent withdrawals

    @Test
    void testConcurrentWithdrawals() throws Exception {
        AtomicInteger successCount = new AtomicInteger(0);
        CountDownLatch latch = new CountDownLatch(10);
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 10; i++) {
            executor.submit(() -> {
                try {
                    boolean success = dao.withdrawMoney(savingsAccount, new BigDecimal("10.00"));
                    if (success) successCount.incrementAndGet();
                } catch (NotFoundException | SQLException e) {
                    fail(e);
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await(10, TimeUnit.SECONDS);
        executor.shutdown();

        assertEquals(10, successCount.get());
        assertEquals(new BigDecimal("400.00"), dao.checkBalance(savingsAccount));
    }

    // 15. Test transaction rollback on failure

    @Test
    void testTransactionRollbackOnFailure() throws SQLException, NotFoundException {

        // Initial balance
        BigDecimal initialBalance = dao.checkBalance(savingsAccount);

        // This transfer should fail, causing a rollback
        boolean success = dao.fundTransfer(
                savingsAccount,
                currentAccount,
                new BigDecimal("600.00") // Exceeds savings account balance
        );

        assertFalse(success);

        // Balance should remain unchanged
        assertEquals(initialBalance, dao.checkBalance(savingsAccount));
        assertEquals(new BigDecimal("0.00"), dao.checkBalance(currentAccount));
    }

    @Test
    void testVerySmallDeposit() throws SQLException {
        assertTrue(dao.depositMoney(savingsAccount, new BigDecimal("0.01")));
        assertEquals(new BigDecimal("500.01"), dao.checkBalance(savingsAccount));
    }

    @Test
    void testZeroAndNullAmounts() {
        assertThrows(IllegalArgumentException.class,
                () -> dao.depositMoney(savingsAccount, BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class,
                () -> dao.withdrawMoney(savingsAccount, null));
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(savingsAccount, currentAccount, null));
    }

    @Test
    void testNaNAmountIsRejectedByBigDecimalParsing() {
        assertThrows(NumberFormatException.class, () -> new BigDecimal("NaN"));
    }

    @Test
    void testZeroTransferAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(savingsAccount, currentAccount, BigDecimal.ZERO));
    }

    @Test
    void testSenderEqualsReceiverThroughDAO() {
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(savingsAccount, savingsAccount, new BigDecimal("100.00")));
    }

    @Test
    void testMissingReceiverTransferRollsBack() throws SQLException {
        BigDecimal senderInitialBalance = dao.checkBalance(savingsAccount);

        assertThrows(NotFoundException.class,
                () -> dao.fundTransfer(savingsAccount, 9999999999L, new BigDecimal("100.00")));

        assertEquals(senderInitialBalance, dao.checkBalance(savingsAccount));
        assertEquals(new BigDecimal("0.00"), dao.checkBalance(currentAccount));
        assertTrue(dao.getTransactionsByAccount(savingsAccount).isEmpty());
    }

    @Test
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testConcurrentTransfers() throws Exception {
        CountDownLatch start = new CountDownLatch(1);
        ExecutorService executor = Executors.newFixedThreadPool(2);
        AtomicInteger successCount = new AtomicInteger(0);

        Callable<Boolean> transfer = () -> {
            start.await();
            return dao.fundTransfer(savingsAccount, currentAccount, new BigDecimal("250.00"));
        };

        Future<Boolean> first = executor.submit(transfer);
        Future<Boolean> second = executor.submit(transfer);
        start.countDown();

        if (first.get()) successCount.incrementAndGet();
        if (second.get()) successCount.incrementAndGet();
        executor.shutdown();

        assertEquals(1, successCount.get());
        assertEquals(new BigDecimal("250.00"), dao.checkBalance(savingsAccount));
        assertEquals(new BigDecimal("250.00"), dao.checkBalance(currentAccount));
    }

    @Test
    void testDepositAndTransferTransactionCounts() throws SQLException, NotFoundException {
        assertTrue(dao.depositMoney(savingsAccount, new BigDecimal("100.00")));
        assertTrue(dao.fundTransfer(savingsAccount, currentAccount, new BigDecimal("100.00")));

        List<Transaction> senderTransactions = dao.getTransactionsByAccount(savingsAccount);
        List<Transaction> receiverTransactions = dao.getTransactionsByAccount(currentAccount);

        assertEquals(2, senderTransactions.size());
        assertEquals(1, receiverTransactions.size());
        assertTrue(senderTransactions.stream()
                .anyMatch(transaction -> "DEPOSIT".equals(transaction.getTransType())));
        assertTrue(senderTransactions.stream()
                .anyMatch(transaction -> "WITHDRAW".equals(transaction.getTransType())));
        assertEquals("DEPOSIT", receiverTransactions.get(0).getTransType());
    }
}