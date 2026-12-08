package com.banking.operations;

import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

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

public class UseBankOperations implements BankOperations {
	private Scanner scanner = new Scanner(System.in);
	private static final Logger LOGGER = LoggerFactory.getLogger(UseBankOperations.class);
	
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
	@Override
	public void createCustomer() {
		// TODO data validation for name, email, phone (10 digit numbers)
		String name = "";
		String email = "";
		String phone = "";

		System.out.println("Enter name: ");
		name = scanner.nextLine();
		System.out.println("Enter email: ");
		email = scanner.nextLine();
		System.out.println("Enter phone number: ");
		phone = scanner.nextLine();
		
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
	    int cust_id = 0;
	
	    try {
	        System.out.println("Enter customer ID: ");
	        cust_id = Integer.parseInt(scanner.nextLine().trim());
	    } catch (NumberFormatException e) {
	        System.out.println("Input must be an integer, invalid customer ID.");
	        return;
	    }
	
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
	
	    System.out.println("Enter account type (Current/Savings): ");
	    String accountType = scanner.nextLine().trim();
	
	    if (!accountType.equalsIgnoreCase("Savings")
	            && !accountType.equalsIgnoreCase("Current")) {
	        System.out.println("Account type must be Savings or Current.");
	        return;
	    }
	
	    BigDecimal balance;
	    try {
	        System.out.println("Enter starting balance: ");
	        balance = new BigDecimal(scanner.nextLine().trim());
	    } catch (NumberFormatException e) {
	        System.out.println("Input must be a valid number, invalid starting balance.");
	        return;
	    }
	
	    if (accountType.equalsIgnoreCase("Savings") && balance.compareTo(new BigDecimal("100")) < 0) {
	        throw new InvalidAmountException("Starting balance must be at least $100.");
	    }
	    if (accountType.equalsIgnoreCase("Current") && balance.compareTo(BigDecimal.ZERO) < 0) {
	        throw new InvalidAmountException("Starting balance must be at least $0.");
	    }
	
	    try {
	        long acct_num = dao.addAccount(cust_id, accountType, balance);
	
	        if (accountType.equalsIgnoreCase("Savings")) {
	            SavingsAccount b = new SavingsAccount(acct_num, cust_id, balance);
	
	            System.out.println("Bank account " + b.getAcct_num()
	                    + " (Savings) has been created for customer " + b.getCust_id() + ".");
	
	        } else {
	            CurrentAccount b = new CurrentAccount(acct_num, cust_id, balance);
	
	            System.out.println("Bank account " + b.getAcct_num()
	                    + " (Current) has been created for customer " + b.getCust_id() + ".");
	        }
	
	    } catch (SQLException e) {
	        System.out.println("Failed to create bank account: " + e.getMessage());
	    }
	}
	
	// 3
	@Override
	public void viewCustomer() throws NotFoundException {
	    int cust_id = 0;

	    try {
	        System.out.println("Enter customer ID: ");
	        cust_id = Integer.parseInt(scanner.nextLine().trim());
	    } catch (NumberFormatException e) {
	        System.out.println("Input must be integer, invalid customer_id.");
	        return;
	    }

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
	    long acct_num = 0;

	    try {
	        System.out.println("Enter bank account number: ");
	        acct_num = Long.parseLong(scanner.nextLine().trim());
	    } catch (NumberFormatException e) {
	        System.out.println("Input must be a number, invalid bank account number.");
	        return;
	    }

	    BigDecimal deposit = BigDecimal.ZERO;

	    try {
	        System.out.println("Enter amount to deposit: ");
	        deposit = new BigDecimal(scanner.nextLine().trim());
	    } catch (NumberFormatException e) {
	        System.out.println("Input must be a number, invalid amount to deposit.");
	        return;
	    }

	    if (deposit.compareTo(BigDecimal.ZERO) <= 0) {
	        throw new InvalidAmountException("Amount must be greater than 0.");
	    }

	    DatabaseDAO dao = new DatabaseDAO();

	    try {
	        boolean success = dao.depositMoney(acct_num, deposit);
	        if (!success) {
	            throw new InvalidAccountException("Bank account with ID " + acct_num + " not found.");
	        }
	        System.out.println("Successfully deposited $" + deposit + " into account " + acct_num + ". Balance is now $" + dao.checkBalance(acct_num) + ".");
	        LOGGER.info("Deposited ${} into account {}", deposit, acct_num);
	    } catch (SQLException e) {
	        System.out.println("Database error: " + e.getMessage());
	    }
	}
	
	// 5
	@Override
	public void withdrawMoney() throws NotFoundException, InvalidAmountException {
	    long acct_num = 0;
	
	    try {
	        System.out.println("Enter bank account number: ");
	        acct_num = Long.parseLong(scanner.nextLine().trim());
	    } catch (NumberFormatException e) {
	        System.out.println("Input must be a valid integer, invalid bank account number.");
	        return;
	    }
	
	    BigDecimal withdraw = BigDecimal.ZERO;
	    try {
	        System.out.println("Enter amount to withdraw: ");
	        withdraw = new BigDecimal(scanner.nextLine().trim());
	    } catch (NumberFormatException e) {
	        System.out.println("Input must be a valid number, invalid amount to withdraw.");
	        return;
	    }
	
	    if (withdraw.compareTo(BigDecimal.ZERO) <= 0) {
	        throw new InvalidAmountException("Amount must be greater than 0.");
	    }
	
	    DatabaseDAO dao = new DatabaseDAO();
	
	    try {
	        boolean success = dao.withdrawMoney(acct_num, withdraw);
	        if (!success) {
	            throw new InsufficientBalanceException("Insufficient balance for this withdrawal.");
	        }
	        System.out.println("Withdrawal of $" + withdraw + " from account " + acct_num + " was successful. Balance is now $" + dao.checkBalance(acct_num) + ".");
	        LOGGER.info("Withdrew ${} from account {}", withdraw, acct_num);
	    } catch (SQLException e) {
	        System.out.println("Database error while processing withdrawal: " + e.getMessage());
	    }
	}
	
	// 6
	@Override
	public void checkBalance() throws NotFoundException {
		long acct_num = 0;
		
		try {
			System.out.println("Enter bank account number: ");
			acct_num = Long.parseLong(scanner.nextLine().trim());
		} catch (NumberFormatException e) {
			System.out.println("Input must be integer, invalid bank account number.");
			return;
		}
		
		DatabaseDAO dao = new DatabaseDAO();
		
		BigDecimal balance = null;
		try {
		    balance = dao.checkBalance(acct_num);
		} catch (SQLException e) {
		    System.out.println("Database error while checking balance: " + e.getMessage());
		    return;
		}
		
		if (balance == null) {
		    throw new InvalidAccountException("Bank account with ID " + acct_num + " not found.");
		}
		
		System.out.println("Balance of $" + balance + " available in account " + acct_num + ".");
	}
	
	// 7
	@Override
	public void fundTransfer() throws NotFoundException, InvalidAmountException {
		long sender_num = 0;
		long receiver_num = 0;
		
		try {
			System.out.println("Enter sender account number: ");
			sender_num = Long.parseLong(scanner.nextLine().trim());
			System.out.println("Enter receiver account number: ");
			receiver_num = Long.parseLong(scanner.nextLine().trim());
		} catch (NumberFormatException e) {
			System.out.println("Input must be integer, invalid account number.");
			return;
		}
		
		if (sender_num < 0 || receiver_num < 0) {
			throw new InvalidAccountException("Account number invalid.");
		}
		else if (sender_num == receiver_num) {
			System.out.println("Account numbers to receive and send cannot be the same.");
			return;
		}
		
		BigDecimal transfer = BigDecimal.ZERO;
		try {
			System.out.println("Enter amount to transfer: ");
			transfer = new BigDecimal(scanner.nextLine().trim());
		} catch (NumberFormatException e) {
			System.out.println("Input must be double, invalid amount to deposit.");
			return;
		}
		
		if (transfer.compareTo(BigDecimal.ZERO) <= 0) {
			throw new InvalidAmountException("Amount must be greater than 0.");
		}
		
		DatabaseDAO dao = new DatabaseDAO();
		
		try {
			boolean success = dao.fundTransfer(sender_num, receiver_num, transfer);
			if (!success) {
			    throw new InsufficientBalanceException("Insufficient balance for transfer.");
			}
	        System.out.println("Transfer of $" + transfer + " from account " + sender_num + " to account " + receiver_num + " was successful!");
	        LOGGER.info("Transferred ${} from account {} to account {}", transfer, sender_num, receiver_num);
			
		} catch (SQLException e) {
	        System.out.println("Database error while processing transfer: " + e.getMessage());
	    }
	}
	
	// 8
	@Override
	public void transactionHistory() throws NotFoundException {
		long acct_num = 0;
		
		try {
			System.out.println("Enter bank account number: ");
			acct_num = Long.parseLong(scanner.nextLine().trim());
		} catch (NumberFormatException e) {
			System.out.println("Input must be integer, invalid bank account number.");
			return;
		}
		
		DatabaseDAO dao = new DatabaseDAO();
		
		try {
			BigDecimal balance = dao.checkBalance(acct_num);
			if (balance == null) {
				throw new InvalidAccountException("Bank account with ID " + acct_num + " not found.");
			}
			
			List<Transaction> transactions = dao.getTransactionsByAccount(acct_num);
			if (transactions.isEmpty()) {
				System.out.println("No transactions have been recorded.");
	            return;
			}
			
			// Using streams
			transactions.stream().forEach(t -> {
		        System.out.println(t);
		        System.out.println("-------------------------");
		    });
		} catch (SQLException e) {
	        System.out.println("Database error while retrieving transaction history: " + e.getMessage());
	    }
	}

}