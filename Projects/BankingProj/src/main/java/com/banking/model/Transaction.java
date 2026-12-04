package com.banking.model;

public class Transaction {
	int transID;
	String transType;
	double amount;
	double balance;
	
	public Transaction(int transID, String transType, double amount, double balance) {
		this.transID = transID;
		this.transType = transType;
		this.amount = amount;
		this.balance = balance;
	}
	
	@Override
	public String toString() {
		return "Transaction ID: " + transID +
	               "\nType: " + transType +
	               "\nAmount: " + amount +
	               "\nBalance After: " + balance;
	}
}
