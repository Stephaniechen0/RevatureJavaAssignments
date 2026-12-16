package com.banking.operations;

import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.banking.database.DatabaseDAO;
import com.banking.exception.InvalidAmountException;
import com.banking.exception.InvalidChoiceException;
import com.banking.exception.NotFoundException;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.model.CurrentAccount;
import com.banking.model.Customer;
import com.banking.model.SavingsAccount;
import com.banking.model.Transaction;
import com.banking.model.BankAccount;

public class UseBankOperations implements BankOperations {
	// Scanner allows normal console input or an injected scanner in tests.
	private final Scanner scanner;

	public UseBankOperations() {
		this(new Scanner(System.in));
	}

	UseBankOperations(Scanner scanner) {
		if (scanner == null) {
			throw new IllegalArgumentException("Scanner cannot be null.");
		}
		this.scanner = scanner;
	}

	private static final Logger LOGGER = LoggerFactory.getLogger(UseBankOperations.class);
	
	// Validation patterns keep user input consistent and prevent invalid database values.
	private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z]+(?:[ '-][A-Za-z]+)*$");
	private static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9]{10}$");
	private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
	private static final Pattern AMOUNT_PATTERN = Pattern.compile("^[0-9]+(?:\\.[0-9]{1,2})?$");
	private static final BigDecimal MAX_BALANCE_AMOUNT = new BigDecimal("99999999.99");

	/**
	 * Reads a non-empty, trimmed value from the console.
	 */
	String readRequiredString(String prompt) {
		while (true) {
			System.out.println(prompt);
			String value = scanner.nextLine().trim();
			if (!value.isEmpty()) {
				return value;
			}
			System.out.println("Input cannot be empty or just spaces.");
		}
	}

	// Name, email, and phone validations are package-visible for testing.
	String readValidName() {
		while (true) {
			String name = readRequiredString("Enter name: ");
			if (NAME_PATTERN.matcher(name).matches()) {
				return name;
			}
			System.out.println("Name must contain letters only and cannot contain numbers or symbols.");
		}
	}

	String readValidEmail() {
		while (true) {
			String email = readRequiredString("Enter email: ");
			if (EMAIL_PATTERN.matcher(email).matches()) {
				return email;
			}
			System.out.println("Enter a valid email address.");
		}
	}

	String readValidPhone() {
		while (true) {
			String phone = readRequiredString("Enter phone number: ");
			if (PHONE_PATTERN.matcher(phone).matches()) {
				return phone;
			}
			System.out.println("Phone number must contain exactly 10 digits, with no letters or symbols.");
		}
	}

	/** Reads a positive integer and repeats until valid input is supplied. */
	int readPositiveInteger(String prompt, String fieldName) {
		while (true) {
			String input = readRequiredString(prompt);
			try {
				int value = Integer.parseInt(input);
				if (value > 0) {
					return value;
				}
				System.out.println(fieldName + " must be greater than zero.");
			} catch (NumberFormatException e) {
				System.out.println(fieldName + " must contain digits only.");
			}
		}
	}

	/** Reads a positive account or other long integer value. */
	long readPositiveLong(String prompt, String fieldName) {
		while (true) {
			String input = readRequiredString(prompt);
			try {
				long value = Long.parseLong(input);
				if (value > 0) {
					return value;
				}
				System.out.println(fieldName + " must be greater than zero.");
			} catch (NumberFormatException e) {
				System.out.println(fieldName + " must contain digits only.");
			}
		}
	}

	// BigDecimal avoids floating-point precision loss for banking amounts.
	BigDecimal readPositiveAmount(String prompt) {
		while (true) {
			String input = readRequiredString(prompt);
			if (input.startsWith("-")) {
				System.out.println("Amount cannot be negative.");
				continue;
			}
			if (!AMOUNT_PATTERN.matcher(input).matches()) {
				System.out.println("Amount must contain digits only, optionally with up to two decimal places.");
				continue;
			}

			BigDecimal amount = new BigDecimal(input);
			if (amount.compareTo(BigDecimal.ZERO) > 0 && amount.compareTo(MAX_BALANCE_AMOUNT) <= 0) {
				return amount;
			}
			System.out.println("Amount must be greater than zero and less than or equal to " + MAX_BALANCE_AMOUNT + ".");
		}
	}
	
	// Starting balances allow zero, while later deposits and withdrawals require positive amounts.
	BigDecimal readNonNegativeAmount(String prompt) {
		while (true) {
			String input = readRequiredString(prompt);
			if (input.startsWith("-")) {
				System.out.println("Starting balance cannot be negative.");
				continue;
			}
			if (!AMOUNT_PATTERN.matcher(input).matches()) {
				System.out.println("Amount must contain digits only, optionally with up to two decimal places.");
				continue;
			}

			BigDecimal amount = new BigDecimal(input);
			if (amount.compareTo(BigDecimal.ZERO) >= 0 && amount.compareTo(MAX_BALANCE_AMOUNT) <= 0) {
				return amount;
			}
			System.out.println("Starting balance must be between $0 and " + MAX_BALANCE_AMOUNT + ".");
		}
	}
	
	/**
	 * Displays the banking menu and validates the selected menu option.
	 */
	@Override
	public int printMenu() throws InvalidChoiceException {
		while (true) {
			System.out.println("====================================\r\n"
					+ "       BANKING MANAGEMENT SYSTEM\r\n"
					+ "====================================\r\n"
					+ "\r\n"
					+ "1. Create Customer\r\n"
					+ "2. Create Bank Account\r\n"
					+ "3. View Customer Details\r\n"
					+ "4. Deposit Money\r\n"
					+ "5. Withdraw Money\r\n"
					+ "6. Check Account Balance\r\n"
					+ "7. Transfer Money\r\n"
					+ "8. View Transaction History\r\n"
					+ "9. Exit\r\n"
					+ "\r\n"
					+ "Enter your choice:");
			
			int choice = 0;
			
			try {
				choice = Integer.parseInt(scanner.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Invalid choice, choice must be a number.");
		        continue;  
			}
			
			if (choice > 0 && choice < 10) {
				return choice;
			}
			else {
				throw new InvalidChoiceException("Invalid choice, choose a number between 1-9.");
			}
		} 
	}

	/**
	 * Menu option 1: validates customer fields and creates a Customer model object.
	 */
	@Override
	public void createCustomer() {
		String name = readValidName();
		String email = readValidEmail();
		String phone = readValidPhone();
		
		DatabaseDAO dao = new DatabaseDAO();
		
		try {
			Customer customer = new Customer(name, email, phone);
			int customerId = dao.addCustomer(customer);
			System.out.println(name + " has been added with customer ID " + customerId + ".");
		} catch (SQLException e) {
			System.out.println("Failed to create customer: " + e.getMessage());
		}
	}
	
	/**
	 * Menu option 2: verifies the customer, validates the account type and balance,
	 * then creates a SavingsAccount or CurrentAccount object.
	 */
	@Override
	public void createBankAccount() throws NotFoundException, InvalidAmountException {
		int customerId = readPositiveInteger("Enter customer ID: ", "Customer ID");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			Customer customerLookup = new Customer(customerId, null, null, null);
			Customer customer = dao.getCustomerById(customerLookup);
			if (customer == null) {
				throw new NotFoundException("Customer with ID " + customerId + " not found.");
			}
		} catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
			return;
		}

		String accountType;
		while (true) {
			accountType = readRequiredString("Enter account type (Current/Savings): ");
			if (accountType.equalsIgnoreCase("Savings") || accountType.equalsIgnoreCase("Current")) {
				break;
			}
			System.out.println("Account type must be Savings or Current.");
		}

		// Savings accounts require a starting balance of at least $100.
		BigDecimal balance = readNonNegativeAmount("Enter starting balance: ");
		if (accountType.equalsIgnoreCase("Savings") && balance.compareTo(new BigDecimal("100")) < 0) {
			throw new InvalidAmountException("Starting balance must be at least $100.");
		}

		try {
			BankAccount account = accountType.equalsIgnoreCase("Savings")
					? new SavingsAccount(0, customerId, balance)
					: new CurrentAccount(0, customerId, balance);

			dao.addAccount(account);
			System.out.println("Bank account " + account.getAcct_num()
					+ " (" + account.getAcct_type() + ") has been created for customer "
					+ account.getCust_id() + ".");
		} catch (SQLException e) {
			System.out.println("Failed to create bank account: " + e.getMessage());
		}
	}
	
	/** Menu option 3: retrieves and prints customer details. */
	@Override
	public void viewCustomer() throws NotFoundException {
		int customerId = readPositiveInteger("Enter customer ID: ", "Customer ID");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			Customer customerLookup = new Customer(customerId, null, null, null);
			Customer customer = dao.getCustomerById(customerLookup);
			if (customer == null) {
				throw new NotFoundException("Customer with ID " + customerId + " not found.");
			}
			System.out.println("ID: " + customer.getCust_id());
			System.out.println("Name: " + customer.getName());
			System.out.println("Email: " + customer.getEmail());
			System.out.println("Phone Number: " + customer.getPhone());
		} catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
		}
	}
	
	/** Menu option 4: creates an account model for a deposit and prints the updated balance. */
	@Override
	public void depositMoney() throws NotFoundException, InvalidAmountException {
		long accountNumber = readPositiveLong("Enter bank account number: ", "Bank account number");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			BankAccount account = new BankAccount(accountNumber);
			if (dao.checkBalance(account) == null) {
				throw new InvalidAccountException("Bank account with ID " + accountNumber + " not found.");
			}

			BigDecimal deposit = readPositiveAmount("Enter amount to deposit: ");
			boolean success = dao.depositMoney(account, deposit);
			if (!success) {
				throw new InvalidAccountException("Bank account with ID " + accountNumber + " not found.");
			}
			System.out.println("Successfully deposited $" + deposit + " into account " + accountNumber
					+ ". Balance is now $" + dao.checkBalance(account) + ".");
			LOGGER.info("Deposited ${} into account {}", deposit, accountNumber);
		} catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
		}
	}
	
	/** Menu option 5: creates an account model and processes a withdrawal. */
	@Override
	public void withdrawMoney() throws NotFoundException, InvalidAmountException {
		long accountNumber = readPositiveLong("Enter bank account number: ", "Bank account number");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			BankAccount account = new BankAccount(accountNumber);
			if (dao.checkBalance(account) == null) {
				throw new InvalidAccountException("Bank account with ID " + accountNumber + " not found.");
			}

			BigDecimal withdrawal = readPositiveAmount("Enter amount to withdraw: ");
			boolean success = dao.withdrawMoney(account, withdrawal);
			if (!success) {
				throw new InsufficientBalanceException("Insufficient balance for this withdrawal.");
			}
			System.out.println("Withdrawal of $" + withdrawal + " from account " + accountNumber
					+ " was successful. Balance is now $" + dao.checkBalance(account) + ".");
			LOGGER.info("Withdrew ${} from account {}", withdrawal, accountNumber);
		} catch (SQLException e) {
			System.out.println("Database error while processing withdrawal: " + e.getMessage());
		}
	}
	
	/** Menu option 6: retrieves and prints an account balance. */
	@Override
	public void checkBalance() throws NotFoundException {
		long accountNumber = readPositiveLong("Enter bank account number: ", "Bank account number");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			BankAccount account = new BankAccount(accountNumber);
			BigDecimal balance = dao.checkBalance(account);
			if (balance == null) {
				throw new InvalidAccountException("Bank account with ID " + accountNumber + " not found.");
			}
			System.out.println("Balance of $" + balance + " available in account " + accountNumber + ".");
		} catch (SQLException e) {
			System.out.println("Database error while checking balance: " + e.getMessage());
		}
	}
	
	/** Menu option 7: creates sender and receiver account objects and transfers funds. */
	@Override
	public void fundTransfer() throws NotFoundException, InvalidAmountException {
		long senderNumber = readPositiveLong("Enter sender account number: ", "Sender account number");
		long receiverNumber = readPositiveLong("Enter receiver account number: ", "Receiver account number");

		if (senderNumber == receiverNumber) {
			throw new InvalidAccountException("Account numbers to receive and send cannot be the same.");
		}

		DatabaseDAO dao = new DatabaseDAO();
		try {
			BankAccount senderAccount = new BankAccount(senderNumber);
			BankAccount receiverAccount = new BankAccount(receiverNumber);

			if (dao.checkBalance(senderAccount) == null) {
				throw new InvalidAccountException("Sender account with ID " + senderNumber + " not found.");
			}
			if (dao.checkBalance(receiverAccount) == null) {
				throw new InvalidAccountException("Receiver account with ID " + receiverNumber + " not found.");
			}

			BigDecimal transfer = readPositiveAmount("Enter amount to transfer: ");
			boolean success = dao.fundTransfer(senderAccount, receiverAccount, transfer);
			if (!success) {
				throw new InsufficientBalanceException("Insufficient balance for transfer.");
			}
			System.out.println("Transfer of $" + transfer + " from account " + senderNumber
					+ " to account " + receiverNumber + " was successful!");
			LOGGER.info("Transferred ${} from account {} to account {}", transfer, senderNumber, receiverNumber);
		} catch (SQLException e) {
			System.out.println("Database error while processing transfer: " + e.getMessage());
		}
	}
	
	/** Menu option 8: verifies the account and prints its transaction history. */
	@Override
	public void transactionHistory() throws NotFoundException {
		long accountNumber = readPositiveLong("Enter bank account number: ", "Bank account number");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			BankAccount account = new BankAccount(accountNumber);
			BigDecimal balance = dao.checkBalance(account);
			if (balance == null) {
				throw new InvalidAccountException("Bank account with ID " + accountNumber + " not found.");
			}

			List<Transaction> transactions = dao.getTransactionsByAccount(account);
			if (transactions.isEmpty()) {
				System.out.println("No transactions have been recorded.");
				return;
			}

			transactions.forEach(transaction -> {
				System.out.println(transaction);
				System.out.println("-------------------------");
			});
		} catch (SQLException e) {
			System.out.println("Database error while retrieving transaction history: " + e.getMessage());
		}
	}

}