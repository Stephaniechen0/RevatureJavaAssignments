package com.banking.model;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class BankAccount {
	private static final AtomicInteger new_num = new AtomicInteger(0);
	private static final AtomicInteger new_trans = new AtomicInteger(0);
	int cust_id;
	int acct_num;
	double balance;
	String acct_type;
	ArrayList<Transaction> transactions = new ArrayList<>();
	
	public BankAccount(int cust_id, String acct_type, double balance) {
		this.acct_num = new_num.getAndIncrement();
		this.cust_id = cust_id;
		this.acct_type = acct_type;
		this.balance = balance;
	}
	
	public synchronized void depositMoney(double amount) {
	    balance += amount;
	    transactions.add(new Transaction(new_trans.getAndIncrement(), "Deposit", amount, balance));
	    System.out.println(transactions.get(transactions.size() - 1));
	}

	public synchronized void withdrawMoney(double amount) {
	    balance -= amount;
	    transactions.add(
	        new Transaction(new_trans.getAndIncrement(), "Withdrawal", amount, balance)
	    );
	    System.out.println(transactions.get(transactions.size() - 1));
	}
	
	public synchronized double getBalance() {
	    return balance;
	}

	public synchronized ArrayList<Transaction> getTransactions() {
	    return new ArrayList<>(transactions);
	}


	public synchronized void setCust_id(int cust_id) {
		this.cust_id = cust_id;
	}

	public synchronized int getCust_id() {
		return cust_id;
	}
	public synchronized void setAcct_num(int acct_num) {
		this.acct_num = acct_num;
	}

	public synchronized int getAcct_num() {
		return acct_num;
	}
	
	public synchronized void setAcct_type(String acct_type) {
		this.acct_type = acct_type;
	}
	
	public synchronized String getAcct_type() {
		return acct_type;
	}
		
	public synchronized void setBalance(double balance) {
		this.balance = balance;
	}
}