package com.banking.model;

public class SavingsAccount extends BankAccount {	
	public SavingsAccount(long acct_num, int cust_id, double balance) {
		super(acct_num, cust_id, "SAVINGS", balance);
	}
}
