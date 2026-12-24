package com.banking.model;

import java.math.BigDecimal;

public class SavingsAccount extends BankAccount {	
	public SavingsAccount(long acct_num, int cust_id, BigDecimal balance) {
		super(acct_num, cust_id, "SAVINGS", balance);
	}
}