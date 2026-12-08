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
	// Creates a scanner for normal console input. Tests can provide their own scanner.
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
	
	private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z]+(?:[ '-][A-Za-z]+)*$");
	private static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9]{10}$");
	private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
	private static final Pattern AMOUNT_PATTERN = Pattern.compile("^[0-9]+(?:\\.[0-9]{1,2})?$");
	private static final BigDecimal MAX_BALANCE_AMOUNT = new BigDecimal("99999999.99");

	// Reusable prompt methods prevent blank or whitespace-only values.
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
	
	BigDecimal readNonNegativeAmount(String prompt) {
		while (true) {
			String input = readRequiredString(prompt);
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
	
	// Displays the menu and keeps asking until the user chooses a valid menu number.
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

	// 1	
	// Customer names, emails, and phones are validated before database insertion.
	@Override
	public void createCustomer() {
		String name = "";
		String email = "";
		String phone = "";

		name = readValidName();
		email = readValidEmail();
		phone = readValidPhone();
		
		DatabaseDAO dao = new DatabaseDAO();
		
		try {
		    int customerId = dao.addCustomer(name, email, phone);
		    System.out.println(name + " has been added with customer ID " + customerId + ".");
		} catch (SQLException e) {
		    System.out.println("Failed to create customer: " + e.getMessage());
		}
	}
	
	// 2
	@Override
	public void createBankAccount() throws NotFoundException, InvalidAmountException {
		int cust_id = readPositiveInteger("Enter customer ID: ", "Customer ID");

		DatabaseDAO dao = new DatabaseDAO();

		try {
			Customer customer = dao.getCustomerById(cust_id);
			if (customer == null) {
				throw new NotFoundException("Customer with ID " + cust_id + " not found.");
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

		// Starting balance is validated before constructing the account object.
		BigDecimal balance = readNonNegativeAmount("Enter starting balance: ");
		if (accountType.equalsIgnoreCase("Savings") && balance.compareTo(new BigDecimal("100")) < 0) {
			throw new InvalidAmountException("Starting balance must be at least $100.");
		}

		try {
			BankAccount account = accountType.equalsIgnoreCase("Savings")
					? new SavingsAccount(0, cust_id, balance)
					: new CurrentAccount(0, cust_id, balance);

			dao.addAccount(account);
			System.out.println("Bank account " + account.getAcct_num()
					+ " (" + account.getAcct_type() + ") has been created for customer "
					+ account.getCust_id() + ".");
		} catch (SQLException e) {
			System.out.println("Failed to create bank account: " + e.getMessage());
		}
	}
	
	// 3
	@Override
	public void viewCustomer() throws NotFoundException {
		int cust_id = readPositiveInteger("Enter customer ID: ", "Customer ID");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			Customer c = dao.getCustomerById(cust_id);
			if (c == null) {
				throw new NotFoundException("Customer with ID " + cust_id + " not found.");
			}
			System.out.println("ID: " + c.getCust_id());
			System.out.println("Name: " + c.getName());
			System.out.println("Email: " + c.getEmail());
			System.out.println("Phone Number: " + c.getPhone());
		} catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
		}
	}
	
	// 4
	@Override
	public void depositMoney() throws NotFoundException, InvalidAmountException {
		long acct_num = readPositiveLong("Enter bank account number: ", "Bank account number");
		BigDecimal deposit = readPositiveAmount("Enter amount to deposit: ");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			BankAccount account = new BankAccount(acct_num);
			boolean success = dao.depositMoney(account, deposit);
			if (!success) {
				throw new InvalidAccountException("Bank account with ID " + acct_num + " not found.");
			}
			System.out.println("Successfully deposited $" + deposit + " into account " + acct_num
					+ ". Balance is now $" + dao.checkBalance(account) + ".");
			LOGGER.info("Deposited ${} into account {}", deposit, acct_num);
		} catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
		}
	}
	
	// 5
	@Override
	public void withdrawMoney() throws NotFoundException, InvalidAmountException {
		long acct_num = readPositiveLong("Enter bank account number: ", "Bank account number");
		BigDecimal withdraw = readPositiveAmount("Enter amount to withdraw: ");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			BankAccount account = new BankAccount(acct_num);
			boolean success = dao.withdrawMoney(account, withdraw);
			if (!success) {
				throw new InsufficientBalanceException("Insufficient balance for this withdrawal.");
			}
			System.out.println("Withdrawal of $" + withdraw + " from account " + acct_num
					+ " was successful. Balance is now $" + dao.checkBalance(account) + ".");
			LOGGER.info("Withdrew ${} from account {}", withdraw, acct_num);
		} catch (SQLException e) {
			System.out.println("Database error while processing withdrawal: " + e.getMessage());
		}
	}
	
	// 6
	@Override
	public void checkBalance() throws NotFoundException {
		long acct_num = readPositiveLong("Enter bank account number: ", "Bank account number");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			BankAccount account = new BankAccount(acct_num);
			BigDecimal balance = dao.checkBalance(account);
			if (balance == null) {
				throw new InvalidAccountException("Bank account with ID " + acct_num + " not found.");
			}
			System.out.println("Balance of $" + balance + " available in account " + acct_num + ".");
		} catch (SQLException e) {
			System.out.println("Database error while checking balance: " + e.getMessage());
		}
	}
	
	// 7
	@Override
	public void fundTransfer() throws NotFoundException, InvalidAmountException {
		long sender_num = readPositiveLong("Enter sender account number: ", "Sender account number");
		long receiver_num = readPositiveLong("Enter receiver account number: ", "Receiver account number");

		if (sender_num == receiver_num) {
			throw new InvalidAccountException("Account numbers to receive and send cannot be the same.");
		}

		BigDecimal transfer = readPositiveAmount("Enter amount to transfer: ");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			BankAccount senderAccount = new BankAccount(sender_num);
			BankAccount receiverAccount = new BankAccount(receiver_num);
			boolean success = dao.fundTransfer(senderAccount, receiverAccount, transfer);
			if (!success) {
				throw new InsufficientBalanceException("Insufficient balance for transfer.");
			}
			System.out.println("Transfer of $" + transfer + " from account " + sender_num
					+ " to account " + receiver_num + " was successful!");
			LOGGER.info("Transferred ${} from account {} to account {}", transfer, sender_num, receiver_num);
		} catch (SQLException e) {
			System.out.println("Database error while processing transfer: " + e.getMessage());
		}
	}
	
	// 8
	@Override
	public void transactionHistory() throws NotFoundException {
		long acct_num = readPositiveLong("Enter bank account number: ", "Bank account number");
		DatabaseDAO dao = new DatabaseDAO();

		try {
			BankAccount account = new BankAccount(acct_num);
			BigDecimal balance = dao.checkBalance(account);
			if (balance == null) {
				throw new InvalidAccountException("Bank account with ID " + acct_num + " not found.");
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