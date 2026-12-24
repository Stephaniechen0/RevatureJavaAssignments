package com.banking.model;

import java.math.BigDecimal;

public class CurrentAccount extends BankAccount {
    public CurrentAccount(long acct_num, int cust_id, BigDecimal balance) {
        super(acct_num, cust_id, "CURRENT", balance);
    }
}