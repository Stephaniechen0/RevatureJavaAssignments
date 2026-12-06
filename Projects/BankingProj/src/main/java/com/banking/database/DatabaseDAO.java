
package com.banking.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import com.banking.exception.NotFoundException;
import com.banking.model.Customer;
import com.banking.model.Transaction;

public class DatabaseDAO {
    public int addCustomer(String name, String email, String phone) throws SQLException {
        String sql = "INSERT INTO customers (customer_name, email, phone) VALUES (?, ?, ?)";

        // Returns the generated customer ID after successfully inserting the customer.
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

    public long addAccount(int customerId, String accountType, double balance) throws SQLException {
        String sql = "INSERT INTO accounts (customer_id, account_type, balance) "
                   + "VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, customerId);
            statement.setString(2, accountType.toUpperCase(Locale.ROOT));
            statement.setDouble(3, balance);

            statement.executeUpdate();
            
            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }
        
        throw new SQLException("Creating account failed. No account number was generated.");
    }

    public boolean depositMoney(long accountNumber, double amount) throws SQLException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        String updateSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
        String insertSql = "INSERT INTO transactions "
                         + "(account_number, transaction_type, amount) VALUES (?, ?, ?)";

        // Update the balance, then record the transaction.
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement updateStatement = conn.prepareStatement(updateSql);
                 PreparedStatement insertStatement = conn.prepareStatement(insertSql)) {

                updateStatement.setDouble(1, amount);
                updateStatement.setLong(2, accountNumber);

                int rowsUpdated = updateStatement.executeUpdate();

                if (rowsUpdated == 0) {
                    conn.rollback();
                    return false;
                }

                // Record transaction
                insertStatement.setLong(1, accountNumber);
                insertStatement.setString(2, "DEPOSIT");
                insertStatement.setDouble(3, amount);

                insertStatement.executeUpdate();

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public boolean withdrawMoney(long accountNumber, double amount) throws SQLException, NotFoundException {
        if (amount <= 0) {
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

                updateStatement.setDouble(1, amount);
                updateStatement.setLong(2, accountNumber);
                updateStatement.setDouble(3, amount);
                updateStatement.setDouble(4, amount);

                int rowsUpdated = updateStatement.executeUpdate();

                if (rowsUpdated == 0) {
                    checkStatement.setLong(1, accountNumber);

                    try (ResultSet rs = checkStatement.executeQuery()) {
                        if (rs.next()) {
                            conn.rollback();
                            return false; // Account exists, but balance is insufficient.
                        }
                        conn.rollback();
                        throw new NotFoundException("Account not found.");
                    }
                }

                // Record transaction
                insertStatement.setLong(1, accountNumber);
                insertStatement.setString(2, "WITHDRAW");
                insertStatement.setDouble(3, amount);

                insertStatement.executeUpdate();

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

	public boolean fundTransfer(long senderAccount, long receiverAccount, double amount) throws SQLException, NotFoundException {
	    if (amount <= 0) {
	        throw new IllegalArgumentException("Transfer amount must be greater than zero.");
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
	                    throw new NotFoundException("Sender account not found.");
	                }
	            }
	
	            // Receiver exists?
	            checkStatement.setLong(1, receiverAccount);
	
	            try (ResultSet rs = checkStatement.executeQuery()) {
	                if (!rs.next()) {
	                    conn.rollback();
	                    throw new NotFoundException("Receiver account not found.");
	                }
	            }
	
	            // Withdraw first
	            withdrawStatement.setDouble(1, amount);
	            withdrawStatement.setLong(2, senderAccount);
	            withdrawStatement.setDouble(3, amount);
	            withdrawStatement.setDouble(4, amount);
	
	            int rowsWithdrawn = withdrawStatement.executeUpdate();
	            if (rowsWithdrawn == 0) {
	                conn.rollback();
	                return false; // Insufficient balance.
	            }
	
	            // Deposit second
	            depositStatement.setDouble(1, amount);
	            depositStatement.setLong(2, receiverAccount);
	
	            int rowsDeposited = depositStatement.executeUpdate();
	            if (rowsDeposited == 0) {
	                conn.rollback();
	                throw new NotFoundException("Receiver account not found.");
	            }
	
	            // Record transaction: sender w/ reference number
	            insertStatement.setLong(1, senderAccount);
	            insertStatement.setString(2, "WITHDRAW");
	            insertStatement.setDouble(3, amount);
	            insertStatement.setString(4, referenceNumber);
	            insertStatement.executeUpdate();
	
	            // Record transaction: receiver w/ reference number
	            insertStatement.setLong(1, receiverAccount);
	            insertStatement.setString(2, "DEPOSIT");
	            insertStatement.setDouble(3, amount);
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

    public double checkBalance(long accountNumber) throws SQLException {
    	String sql = "SELECT balance FROM accounts WHERE account_number = ?";
    	
    	try (Connection conn = DBConnection.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql)) {

               statement.setLong(1, accountNumber);

               try (ResultSet rs = statement.executeQuery()) {
                   if (rs.next()) {
                       return rs.getDouble("balance");
                   }
               }
           }

           return -1;
    }

    public List<Transaction> getTransactionsByAccount(long accountNumber) throws SQLException {
    	List<Transaction> transactions = new ArrayList<>();

    	String sql = "SELECT * FROM transactions WHERE account_number = ?";
    	
    	try (Connection conn = DBConnection.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql)) {
    		
    		statement.setLong(1, accountNumber);
    		
    		try (ResultSet rs = statement.executeQuery()) {
    			 while (rs.next()) {
	                Transaction transaction = new Transaction(
	                    rs.getInt("transaction_id"),
	                    rs.getLong("account_number"),
	                    rs.getString("transaction_type"),
	                    rs.getDouble("amount"),
	                    rs.getTimestamp("transaction_date")
	                );

	                transactions.add(transaction);
	            }
    		}
    	}
    	
    	return transactions;
    }


}
