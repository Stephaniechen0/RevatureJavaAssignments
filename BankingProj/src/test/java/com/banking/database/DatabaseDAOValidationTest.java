package com.banking.database;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.banking.model.BankAccount;
import com.banking.model.Customer;

class DatabaseDAOValidationTest {

    private final DatabaseDAO dao = new DatabaseDAO();

    @Test
    void testAddCustomerNullValidation() {
        assertThrows(IllegalArgumentException.class, () -> dao.addCustomer(null));
    }

    @Test
    void testGetCustomerNullValidation() {
        assertThrows(IllegalArgumentException.class, () -> dao.getCustomerById(null));
    }

    @Test
    void testAddAccountValidation() {
        assertThrows(IllegalArgumentException.class, () -> dao.addAccount(null));
        assertThrows(IllegalArgumentException.class,
                () -> dao.addAccount(new BankAccount(1L, 1, null, BigDecimal.ZERO)));
        assertThrows(IllegalArgumentException.class,
                () -> dao.addAccount(new BankAccount(1L, 1, "SAVINGS", null)));
    }

    @Test
    void testDepositValidation() {
        assertThrows(IllegalArgumentException.class, () -> dao.depositMoney(null, BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class,
                () -> dao.depositMoney(new BankAccount(1L), null));
        assertThrows(IllegalArgumentException.class,
                () -> dao.depositMoney(new BankAccount(1L), BigDecimal.ZERO));
    }

    @Test
    void testWithdrawalValidation() {
        assertThrows(IllegalArgumentException.class, () -> dao.withdrawMoney(null, BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class,
                () -> dao.withdrawMoney(new BankAccount(1L), null));
        assertThrows(IllegalArgumentException.class,
                () -> dao.withdrawMoney(new BankAccount(1L), BigDecimal.ZERO));
    }

    @Test
    void testTransferValidation() {
        BankAccount account = new BankAccount(1L);
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(null, account, BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(account, null, BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(account, new BankAccount(2L), null));
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(account, new BankAccount(2L), BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class,
                () -> dao.fundTransfer(account, account, BigDecimal.ONE));
    }

    @Test
    void testLookupValidation() {
        assertThrows(IllegalArgumentException.class, () -> dao.checkBalance(null));
        assertThrows(IllegalArgumentException.class, () -> dao.getTransactionsByAccount(null));
    }
}
