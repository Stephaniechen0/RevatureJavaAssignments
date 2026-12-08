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
    // Handles customer and account database operations, including money transactions.

    public int addCustomer(String name, String email, String phone) throws SQLException {
        String sql = "INSERT INTO customers (customer_name, email, phone) VALUES (?, ?, ?)";

        // Returns the generated customer ID after successfully inserting
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, phone);

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        
        throw new SQLException("Creating customer failed.");
    }

    public Customer getCustomerById(int customerId) throws SQLException {
        String sql = "SELECT * FROM customers WHERE customer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, customerId);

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

        return null;
    }

    public long addAccount(BankAccount account) throws SQLException {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }

        // Inserts the account and stores the generated number in the account object.
        long generatedNumber = addAccount(
            account.getCustomerId(),
            account.getAccountType(),
            account.getBalance()
        );
        account.setAcct_num(generatedNumber);
        return generatedNumber;
    }

    // Inserts account fields directly and returns the generated account number.
    public long addAccount(int customerId, String accountType, BigDecimal balance) throws SQLException {
        if (accountType == null) {
            throw new IllegalArgumentException("Account type cannot be null.");
        }
        if (balance == null) {
            throw new IllegalArgumentException("Starting balance cannot be null.");
        }

        String sql = "INSERT INTO accounts (customer_id, account_type, balance) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, customerId);
            statement.setString(2, accountType.toUpperCase(Locale.ROOT));
            statement.setBigDecimal(3, balance);
            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }

        throw new SQLException("Creating account failed. No account number was generated.");
    }

    public boolean depositMoney(long accountNumber, BigDecimal amount) throws SQLException {
        if (amount == null) {
            throw new IllegalArgumentException("Deposit amount cannot be null.");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        String updateSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
        String insertSql = "INSERT INTO transactions (account_number, transaction_type, amount) VALUES (?, ?, ?)";

        // Update the balance, then record the transaction
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement updateStatement = conn.prepareStatement(updateSql);
                 PreparedStatement insertStatement = conn.prepareStatement(insertSql)) {

                updateStatement.setBigDecimal(1, amount);
                updateStatement.setLong(2, accountNumber);

                int rowsUpdated = updateStatement.executeUpdate();

                // Checks if account exists
                if (rowsUpdated == 0) {
                    conn.rollback();
                    throw new InvalidAccountException("Bank account " + accountNumber + " not found.");
                }

                // Record transaction
                insertStatement.setLong(1, accountNumber);
                insertStatement.setString(2, "DEPOSIT");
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

    public boolean withdrawMoney(long accountNumber, BigDecimal amount) throws SQLException, NotFoundException {
        if (amount == null) {
            throw new IllegalArgumentException("Withdrawal amount cannot be null.");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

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
                        conn.rollback();
                        throw new InvalidAccountException("Bank account " + accountNumber + " not found.");
                    }
                }

                // Record transaction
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

	// Transfers money as one database transaction and records both sides with the same reference.
	public boolean fundTransfer(long senderAccount, long receiverAccount, BigDecimal amount) throws SQLException, NotFoundException {
	    if (amount == null) {
	        throw new IllegalArgumentException("Transfer amount cannot be null.");
	    }
	    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
	        throw new IllegalArgumentException("Transfer amount must be greater than zero.");
	    }
	    if (senderAccount == receiverAccount) {
	        throw new IllegalArgumentException("Sender and receiver accounts must be different.");
	    }
	
	    String withdrawSql = "UPDATE accounts SET balance = balance - ? "
	            + "WHERE account_number = ? "
	            + "AND ((account_type = 'CURRENT' AND balance - ? >= 0) "
	            + "OR (account_type = 'SAVINGS' AND balance - ? >= 100))";
	    String depositSql = "UPDATE accounts SET balance = balance + ? "
	            + "WHERE account_number = ?";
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
	
	        	// Sender exists?
	        	checkStatement.setLong(1, senderAccount);
	
	            try (ResultSet rs = checkStatement.executeQuery()) {
	                if (!rs.next()) {
	                    conn.rollback();
	                    throw new InvalidAccountException("Sender account " + senderAccount + " not found.");
	                }
	            }
	
	            // Receiver exists?
	            checkStatement.setLong(1, receiverAccount);
	
	            try (ResultSet rs = checkStatement.executeQuery()) {
	                if (!rs.next()) {
	                    conn.rollback();
	                    throw new InvalidAccountException("Receiver account " + receiverAccount + " not found.");
	                }
	            }
	
	            // Withdraw first
	            withdrawStatement.setBigDecimal(1, amount);
	            withdrawStatement.setLong(2, senderAccount);
	            withdrawStatement.setBigDecimal(3, amount);
	            withdrawStatement.setBigDecimal(4, amount);
	
	            int rowsWithdrawn = withdrawStatement.executeUpdate();
	            if (rowsWithdrawn == 0) {
	                conn.rollback();
	                throw new InsufficientBalanceException("Insufficient balance for transfer.");
	            }
	
	            // Deposit second
	            depositStatement.setBigDecimal(1, amount);
	            depositStatement.setLong(2, receiverAccount);
	
	            int rowsDeposited = depositStatement.executeUpdate();
	            if (rowsDeposited == 0) {
	                conn.rollback();
	                throw new InvalidAccountException("Receiver account " + receiverAccount + " not found.");
	            }
	
	            // Record transaction: sender w/ reference number
	            insertStatement.setLong(1, senderAccount);
	            insertStatement.setString(2, "WITHDRAW");
	            insertStatement.setBigDecimal(3, amount);
	            insertStatement.setString(4, referenceNumber);
	            insertStatement.executeUpdate();
	
	            // Record transaction: receiver w/ reference number
	            insertStatement.setLong(1, receiverAccount);
	            insertStatement.setString(2, "DEPOSIT");
	            insertStatement.setBigDecimal(3, amount);
	            insertStatement.setString(4, referenceNumber);
	            insertStatement.executeUpdate();
	
	            conn.commit();
	            System.out.println("Transfer reference: " + referenceNumber);
	            return true;
	        } catch (SQLException e) {
	            conn.rollback();
	            throw e;
	        }
	    }
	}

    public BigDecimal checkBalance(long accountNumber) throws SQLException {
        String sql = "SELECT balance FROM accounts WHERE account_number = ?";

        // checks balance for an account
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

    public List<Transaction> getTransactionsByAccount(long accountNumber) throws SQLException {
        List<Transaction> transactions = new ArrayList<>();

        String sql = "SELECT * FROM transactions WHERE account_number = ?";

        // get transactions database associated with an account
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setLong(1, accountNumber);

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    Transaction transaction = new Transaction(
                        rs.getInt("transaction_id"),
                        rs.getLong("account_number"),
                        rs.getString("transaction_type"),
                        rs.getBigDecimal("amount"),
                        rs.getTimestamp("transaction_date")
                    );

                    transactions.add(transaction);
                }
            }
        }

        return transactions;
    }

    // Overloaded methods for backward compatibility
    public boolean depositMoney(BankAccount account, BigDecimal amount) throws SQLException {
        return depositMoney(account.getAccountNumber(), amount);
    }

    public boolean withdrawMoney(BankAccount account, BigDecimal amount) throws SQLException, NotFoundException {
        return withdrawMoney(account.getAccountNumber(), amount);
    }

    public boolean fundTransfer(BankAccount sender, BankAccount receiver, BigDecimal amount) throws SQLException, NotFoundException {
        return fundTransfer(sender.getAccountNumber(), receiver.getAccountNumber(), amount);
    }

    public BigDecimal checkBalance(BankAccount account) throws SQLException {
        return checkBalance(account.getAccountNumber());
    }

    public List<Transaction> getTransactionsByAccount(BankAccount account) throws SQLException {
        return getTransactionsByAccount(account.getAccountNumber());
    }
}