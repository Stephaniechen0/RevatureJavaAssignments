package com.banking;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import com.banking.exception.InvalidChoiceException;
import com.banking.operations.BankOperations;

class BankingManagementSystemTest {

    @Test
    void testAllMenuRoutes() {
        BankOperations operations = mock(BankOperations.class);
        when(operations.printMenu()).thenReturn(1, 2, 3, 4, 5, 6, 7, 8, 9);

        BankingManagementSystem.run(operations);

        verify(operations).createCustomer();
        verify(operations).createBankAccount();
        verify(operations).viewCustomer();
        verify(operations).depositMoney();
        verify(operations).withdrawMoney();
        verify(operations).checkBalance();
        verify(operations).fundTransfer();
        verify(operations).transactionHistory();
    }

    @Test
    void testInvalidMenuChoiceIsRetried() {
        BankOperations operations = mock(BankOperations.class);
        when(operations.printMenu())
                .thenThrow(new InvalidChoiceException("Invalid choice"))
                .thenReturn(9);

        BankingManagementSystem.run(operations);
    }
}
