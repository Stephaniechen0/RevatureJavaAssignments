package com.banking.model;

public class CurrentAccount extends BankAccount {
	public CurrentAccount(long acct_num, int cust_id, double balance) {
		super(acct_num, cust_id, "CURRENT", balance);
	}
}
