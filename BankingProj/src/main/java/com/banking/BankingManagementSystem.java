package com.banking;

import com.banking.exception.InvalidAccountException;
import com.banking.exception.InvalidAmountException;
import com.banking.exception.InvalidChoiceException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.NotFoundException;
import com.banking.operations.BankOperations;
import com.banking.operations.UseBankOperations;

public class BankingManagementSystem {
	// Starts the banking menu and sends each menu choice to the operation class.
	public static void main(String[] args) {
		run(new UseBankOperations());
	}

	public static void run(BankOperations bms) {

		boolean exit = false;
		int choice = 0;
		while (!exit) {
			try {
				choice = bms.printMenu();
			} catch (InvalidChoiceException e) {
				System.out.println(e.getMessage() + "\n");
				continue;
			}
				
			// Routes the selected menu choice to the matching banking operation.
			switch (choice) {
				case 1:
					// Customer values are validated inside UseBankOperations before reaching this method.
					bms.createCustomer();
					break;
				case 2:
					try {
						bms.createBankAccount();
					} catch (NotFoundException e) {
						System.out.println(e.getMessage());
					} catch (InvalidAmountException e) {
						System.out.println(e.getMessage());
					} catch (IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
					break;
				case 3:
					try {
						bms.viewCustomer();
					} catch (NotFoundException e) {
						System.out.println(e.getMessage());
					}
					break;
				case 4:
					try {
						bms.depositMoney();
					} catch (NotFoundException e) {
						System.out.println(e.getMessage());
					} catch (InvalidAmountException e) {
						System.out.println(e.getMessage());
					} catch (InvalidAccountException e) {
						System.out.println(e.getMessage());
					} catch (IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
					break;
				case 5:
					try {
						bms.withdrawMoney();
					} catch (NotFoundException e) {
						System.out.println(e.getMessage());
					} catch (InvalidAmountException e) {
						System.out.println(e.getMessage());
					} catch (InvalidAccountException e) {
						System.out.println(e.getMessage());
					} catch (InsufficientBalanceException e) {
						System.out.println(e.getMessage());
					} catch (IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
					break;
				case 6:
					try {
						bms.checkBalance();
					} catch (NotFoundException e) {
						System.out.println(e.getMessage());
					} catch (InvalidAccountException e) {
						System.out.println(e.getMessage());
					} catch (IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
					break;
				case 7:
					try {
						bms.fundTransfer();
					} catch (NotFoundException e) {
						System.out.println(e.getMessage());
					} catch (InvalidAmountException e) {
						System.out.println(e.getMessage());
					} catch (InvalidAccountException e) {
						System.out.println(e.getMessage());
					} catch (InsufficientBalanceException e) {
						System.out.println(e.getMessage());
					} catch (IllegalArgumentException e) {
						System.out.println(e.getMessage());
					}
					break;
				case 8:
					try {
						bms.transactionHistory();
					} catch (NotFoundException e) {
						System.out.println(e.getMessage());
					} catch (InvalidAccountException e) {
						System.out.println(e.getMessage());
					}
					break;
				case 9:
					System.out.println("Exiting banking management system...");
					exit = true;
					break;
			}
			System.out.println();
		}
		System.out.println("Thank you for banking with us.");
	}

}