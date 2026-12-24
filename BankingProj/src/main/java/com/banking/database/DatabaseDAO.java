package com.banking.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import com.banking.exception.InvalidAccountException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.NotFoundException;
import com.banking.model.BankAccount;
import com.banking.model.Customer;
import com.banking.model.Transaction;

public class DatabaseDAO {
    // Handles customer, account, and transaction database operations.

    /**
     * Inserts a customer and stores the generated customer ID in the customer object.
     *
     * @param customer customer data to insert
     * @return the generated customer ID
     * @throws SQLException when the insert or database operation fails
     */
    public int addCustomer(Customer customer) throws SQLException {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }

        // Insert the customer fields and request the database-generated ID.
        String sql = "INSERT INTO customers (customer_name, email, phone) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, customer.getName());
            statement.setString(2, customer.getEmail());
            statement.setString(3, customer.getPhone());

            statement.executeUpdate();

            // Store the generated ID on the passed Customer object.
            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    int customerId = rs.getInt(1);
                    customer.setCust_id(customerId);
                    return customerId;
                }
            }
        }

        throw new SQLException("Creating customer failed.");
    }

    /**
     * Finds a customer using the ID stored in the supplied customer object.
     */
    public Customer getCustomerById(Customer customer) throws SQLException {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }

        String sql = "SELECT * FROM customers WHERE customer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, customer.getCust_id());

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("customer_name"),
                        rs.getString("email"),
                        rs.getString("phone")
                    );
                }
            }
        }

        // A null result indicates that no matching customer exists.
        return null;
    }

    /**
     * Inserts a bank account and stores the generated account number in the account object.
     */
    public long addAccount(BankAccount account) throws SQLException {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }
        if (account.getAccountType() == null) {
            throw new IllegalArgumentException("Account type cannot be null.");
        }
        if (account.getBalance() == null) {
            throw new IllegalArgumentException("Starting balance cannot be null.");
        }

        String sql = "INSERT INTO accounts (customer_id, account_type, balance) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, account.getCustomerId());
            statement.setString(2, account.getAccountType().toUpperCase(Locale.ROOT));
            statement.setBigDecimal(3, account.getBalance());
            statement.executeUpdate();

            // Store the generated account number on the passed account object.
            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    long generatedNumber = rs.getLong(1);
                    account.setAcct_num(generatedNumber);
                    return generatedNumber;
                }
            }
        }

        throw new SQLException("Creating account failed. No account number was generated.");
    }

    /**
     * Deposits money and records a DEPOSIT transaction as one database transaction.
     */
    public boolean depositMoney(BankAccount account, BigDecimal amount) throws SQLException {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }
        if (amount == null) {
            throw new IllegalArgumentException("Deposit amount cannot be null.");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        long accountNumber = account.getAccountNumber();
        String updateSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
        String insertSql = "INSERT INTO transactions (account_number, transaction_type, amount) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement updateStatement = conn.prepareStatement(updateSql);
                 PreparedStatement insertStatement = conn.prepareStatement(insertSql)) {

                updateStatement.setBigDecimal(1, amount);
                updateStatement.setLong(2, accountNumber);

                int rowsUpdated = updateStatement.executeUpdate();

                // No rows means the supplied account does not exist.
                if (rowsUpdated == 0) {
                    conn.rollback();
                    throw new InvalidAccountException("Bank account " + accountNumber + " not found.");
                }

                insertStatement.setLong(1, accountNumber);
                insertStatement.setString(2, "DEPOSIT");
                insertStatement.setBigDecimal(3, amount);
                insertStatement.executeUpdate();

                conn.commit();
                return true;

            } catch (SQLException e) {
                // Undo the balance update if transaction recording fails.
                conn.rollback();
                throw e;
            }
        }
    }

    /**
     * Withdraws money from an account after validating the account balance rules.
     * Savings accounts must remain at or above $100; current accounts cannot go below $0.
     */
    public boolean withdrawMoney(BankAccount account, BigDecimal amount) throws SQLException, NotFoundException {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }
        if (amount == null) {
            throw new IllegalArgumentException("Withdrawal amount cannot be null.");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        long accountNumber = account.getAccountNumber();

        // The WHERE clause enforces the minimum balance for each account type.
        String updateSql = "UPDATE accounts SET balance = balance - ? "
                + "WHERE account_number = ? "
                + "AND ((account_type = 'CURRENT' AND balance - ? >= 0) "
                + "OR (account_type = 'SAVINGS' AND balance - ? >= 100))";

        String checkSql = "SELECT account_number FROM accounts WHERE account_number = ?";
        String insertSql = "INSERT INTO transactions "
                + "(account_number, transaction_type, amount) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement updateStatement = conn.prepareStatement(updateSql);
                 PreparedStatement insertStatement = conn.prepareStatement(insertSql);
                 PreparedStatement checkStatement = conn.prepareStatement(checkSql)) {

                updateStatement.setBigDecimal(1, amount);
                updateStatement.setLong(2, accountNumber);
                updateStatement.setBigDecimal(3, amount);
                updateStatement.setBigDecimal(4, amount);

                int rowsUpdated = updateStatement.executeUpdate();

                if (rowsUpdated == 0) {
                    checkStatement.setLong(1, accountNumber);
                    try (ResultSet rs = checkStatement.executeQuery()) {
                        if (rs.next()) {
                            conn.rollback();
                            throw new InsufficientBalanceException("Insufficient balance for withdrawal.");
                        }

                        // Account exists check: no row means the account was not found.
                        conn.rollback();
                        throw new InvalidAccountException("Bank account " + accountNumber + " not found.");
                    }
                }

                // Record the successful withdrawal only after the balance is updated.
                insertStatement.setLong(1, accountNumber);
                insertStatement.setString(2, "WITHDRAW");
                insertStatement.setBigDecimal(3, amount);
                insertStatement.executeUpdate();

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

	/**
	 * Transfers money between two accounts using one database transaction.
	 * Both the sender and receiver receive transaction records with the same reference number.
	 */
	public boolean fundTransfer(BankAccount sender, BankAccount receiver, BigDecimal amount) throws SQLException, NotFoundException {
	    if (sender == null) {
	        throw new IllegalArgumentException("Sender account cannot be null.");
	    }
	    if (receiver == null) {
	        throw new IllegalArgumentException("Receiver account cannot be null.");
	    }
	    if (amount == null) {
	        throw new IllegalArgumentException("Transfer amount cannot be null.");
	    }
	    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
	        throw new IllegalArgumentException("Transfer amount must be greater than zero.");
	    }

        long senderAccount = sender.getAccountNumber();
        long receiverAccount = receiver.getAccountNumber();
	    if (senderAccount == receiverAccount) {
	        throw new IllegalArgumentException("Sender and receiver accounts must be different.");
	    }
	
        // These statements withdraw from the sender, deposit into the receiver,
        // and insert both transaction records in the same database connection.
	    String withdrawSql = "UPDATE accounts SET balance = balance - ? "
	            + "WHERE account_number = ? "
	            + "AND ((account_type = 'CURRENT' AND balance - ? >= 0) "
	            + "OR (account_type = 'SAVINGS' AND balance - ? >= 100))";
	    String depositSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
	    String checkSql = "SELECT account_number FROM accounts WHERE account_number = ?";
	    String insertSql = "INSERT INTO transactions "
	            + "(account_number, transaction_type, amount, transaction_reference) "
	            + "VALUES (?, ?, ?, ?)";
	
	    String referenceNumber = UUID.randomUUID().toString();
	
	    try (Connection conn = DBConnection.getConnection()) {
	        conn.setAutoCommit(false);
	
	        try (PreparedStatement withdrawStatement = conn.prepareStatement(withdrawSql);
	             PreparedStatement depositStatement = conn.prepareStatement(depositSql);
	             PreparedStatement checkStatement = conn.prepareStatement(checkSql);
	             PreparedStatement insertStatement = conn.prepareStatement(insertSql)) {
	
                // Verify the sender exists before changing any balances.
	            checkStatement.setLong(1, senderAccount);
	            try (ResultSet rs = checkStatement.executeQuery()) {
	                if (!rs.next()) {
	                    conn.rollback();
	                    throw new InvalidAccountException("Sender account " + senderAccount + " not found.");
	                }
	            }
	
                // Verify the receiver exists before changing any balances.
	            checkStatement.setLong(1, receiverAccount);
	            try (ResultSet rs = checkStatement.executeQuery()) {
	                if (!rs.next()) {
	                    conn.rollback();
	                    throw new InvalidAccountException("Receiver account " + receiverAccount + " not found.");
	                }
	            }
	
	            withdrawStatement.setBigDecimal(1, amount);
	            withdrawStatement.setLong(2, senderAccount);
	            withdrawStatement.setBigDecimal(3, amount);
	            withdrawStatement.setBigDecimal(4, amount);
	
	            int rowsWithdrawn = withdrawStatement.executeUpdate();
	            if (rowsWithdrawn == 0) {
	                conn.rollback();
	                throw new InsufficientBalanceException("Insufficient balance for transfer.");
	            }
	
	            depositStatement.setBigDecimal(1, amount);
	            depositStatement.setLong(2, receiverAccount);
	            depositStatement.executeUpdate();
	
                // Record the withdrawal side of the transfer.
	            insertStatement.setLong(1, senderAccount);
	            insertStatement.setString(2, "WITHDRAW");
	            insertStatement.setBigDecimal(3, amount);
	            insertStatement.setString(4, referenceNumber);
	            insertStatement.executeUpdate();
	
                // Record the deposit side using the same transfer reference.
	            insertStatement.setLong(1, receiverAccount);
	            insertStatement.setString(2, "DEPOSIT");
	            insertStatement.setBigDecimal(3, amount);
	            insertStatement.setString(4, referenceNumber);
	            insertStatement.executeUpdate();
	
                // Commit all changes together so the transfer is atomic.
	            conn.commit();
	            System.out.println("Transfer reference: " + referenceNumber);
	            return true;
	        } catch (SQLException e) {
	            conn.rollback();
	            throw e;
	        }
	    }
	}

    /**
     * Retrieves the current balance for a bank account.
     * Returns null when the account number does not exist.
     */
    public BigDecimal checkBalance(BankAccount account) throws SQLException {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }

        long accountNumber = account.getAccountNumber();
        String sql = "SELECT balance FROM accounts WHERE account_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setLong(1, accountNumber);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal("balance");
                }
            }
        }

        return null;
    }

    /**
     * Retrieves all transaction records associated with a bank account.
     */
    public List<Transaction> getTransactionsByAccount(BankAccount account) throws SQLException {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }

        List<Transaction> transactions = new ArrayList<>();
        long accountNumber = account.getAccountNumber();
        String sql = "SELECT * FROM transactions WHERE account_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setLong(1, accountNumber);

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    // Convert each database row into a Transaction model object.
                    transactions.add(new Transaction(
                        rs.getInt("transaction_id"),
                        rs.getLong("account_number"),
                        rs.getString("transaction_type"),
                        rs.getBigDecimal("amount"),
                        rs.getTimestamp("transaction_date"),
                        rs.getString("transaction_reference")
                    ));
                }
            }
        }

        return transactions;
    }
}