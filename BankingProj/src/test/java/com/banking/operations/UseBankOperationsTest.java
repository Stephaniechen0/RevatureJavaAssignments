package com.banking.operations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Collections;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import com.banking.database.DatabaseDAO;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InvalidAmountException;
import com.banking.exception.InvalidChoiceException;
import com.banking.exception.NotFoundException;
import com.banking.model.Customer;

class UseBankOperationsTest {

    @Test
    void testPrintMenuAcceptsValidChoiceAndRejectsInvalidTextAndRange() {
        DatabaseDAO dao = mock(DatabaseDAO.class);
        UseBankOperations operations = new UseBankOperations(new Scanner("abc\n4\n"), dao);
        assertEquals(4, operations.printMenu());

        UseBankOperations invalid = new UseBankOperations(new Scanner("10\n"), dao);
        assertThrows(InvalidChoiceException.class, invalid::printMenu);
    }

    @Test
    void testCreateCustomerUsesInjectedDao() throws SQLException {
        DatabaseDAO dao = mock(DatabaseDAO.class);
        when(dao.addCustomer(any(Customer.class))).thenReturn(25);
        UseBankOperations operations = new UseBankOperations(
                new Scanner("Alice Smith\nalice@example.com\n1234567890\n"), dao);

        operations.createCustomer();
        verify(dao).addCustomer(any(Customer.class));
    }

    @Test
    void testViewCustomerFoundAndNotFound() throws SQLException, NotFoundException {
        DatabaseDAO dao = mock(DatabaseDAO.class);
        Customer customer = new Customer(7, "Alice", "alice@example.com", "1234567890");
        when(dao.getCustomerById(any(Customer.class))).thenReturn(customer);

        UseBankOperations found = new UseBankOperations(new Scanner("7\n"), dao);
        found.viewCustomer();
        verify(dao).getCustomerById(any(Customer.class));

        when(dao.getCustomerById(any(Customer.class))).thenReturn(null);
        UseBankOperations missing = new UseBankOperations(new Scanner("8\n"), dao);
        assertThrows(NotFoundException.class, missing::viewCustomer);
    }

    @Test
    void testCreateSavingsAccountRejectsLowStartingBalance()
            throws SQLException, NotFoundException, InvalidAmountException {
        DatabaseDAO dao = mock(DatabaseDAO.class);
        when(dao.getCustomerById(any(Customer.class))).thenReturn(new Customer(7, null, null, null));
        UseBankOperations operations = new UseBankOperations(
                new Scanner("7\nSavings\n50\n"), dao);

        assertThrows(InvalidAmountException.class, operations::createBankAccount);
    }

    @Test
    void testDepositSuccessAndMissingAccount() throws SQLException, NotFoundException, InvalidAmountException {
        DatabaseDAO dao = mock(DatabaseDAO.class);
        when(dao.checkBalance(any())).thenReturn(new BigDecimal("100.00"), new BigDecimal("125.00"));
        when(dao.depositMoney(any(), any())).thenReturn(true);

        UseBankOperations operations = new UseBankOperations(new Scanner("1001\n25.00\n"), dao);
        operations.depositMoney();
        verify(dao).depositMoney(any(), any());

        when(dao.checkBalance(any())).thenReturn(null);
        UseBankOperations missing = new UseBankOperations(new Scanner("9999\n"), dao);
        assertThrows(InvalidAccountException.class, missing::depositMoney);
    }

    @Test
    void testCheckBalanceFoundAndMissing() throws SQLException, NotFoundException {
        DatabaseDAO dao = mock(DatabaseDAO.class);
        when(dao.checkBalance(any())).thenReturn(new BigDecimal("300.00"));
        new UseBankOperations(new Scanner("1001\n"), dao).checkBalance();

        when(dao.checkBalance(any())).thenReturn(null);
        assertThrows(InvalidAccountException.class,
                () -> new UseBankOperations(new Scanner("9999\n"), dao).checkBalance());
    }

    @Test
    void testFundTransferRejectsSameAccountAndSuccess()
            throws SQLException, NotFoundException, InvalidAmountException {
        DatabaseDAO dao = mock(DatabaseDAO.class);
        UseBankOperations same = new UseBankOperations(new Scanner("1001\n1001\n"), dao);
        assertThrows(InvalidAccountException.class, same::fundTransfer);

        when(dao.checkBalance(any())).thenReturn(new BigDecimal("500.00"));
        when(dao.fundTransfer(any(), any(), any())).thenReturn(true);
        UseBankOperations transfer = new UseBankOperations(
                new Scanner("1001\n1002\n50.00\n"), dao);
        transfer.fundTransfer();
        verify(dao).fundTransfer(any(), any(), any());
    }

    @Test
    void testTransactionHistoryEmptyAndPopulated()
            throws SQLException, NotFoundException, InvalidAccountException {
        DatabaseDAO dao = mock(DatabaseDAO.class);
        when(dao.checkBalance(any())).thenReturn(new BigDecimal("100.00"));
        when(dao.getTransactionsByAccount(any())).thenReturn(Collections.emptyList());

        new UseBankOperations(new Scanner("1001\n"), dao).transactionHistory();
        verify(dao).getTransactionsByAccount(any());

        when(dao.checkBalance(any())).thenReturn(null);
        assertThrows(InvalidAccountException.class,
                () -> new UseBankOperations(new Scanner("9999\n"), dao).transactionHistory());
    }

    @Test
    void testNullDaoIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new UseBankOperations(new Scanner(""), null));
    }
}
