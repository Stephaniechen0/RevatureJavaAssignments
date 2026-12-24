package com.banking.model;

import java.math.BigDecimal;

public class BankAccount {
    private int cust_id;
    private long acct_num;
    private BigDecimal balance;
    private String acct_type;

    public BankAccount(long acct_num, int cust_id, String acct_type, BigDecimal balance) {
        this.acct_num = acct_num;
        this.cust_id = cust_id;
        this.acct_type = acct_type;
        this.balance = balance;
    }

    public BankAccount(long acct_num) {
        this(acct_num, 0, null, null);
    }

    public int getCust_id() {
        return cust_id;
    }

    public void setCust_id(int cust_id) {
        this.cust_id = cust_id;
    }

    public long getAcct_num() {
        return acct_num;
    }

    public void setAcct_num(long acct_num) {
        this.acct_num = acct_num;
    }

    public String getAcct_type() {
        return acct_type;
    }

    public void setAcct_type(String acct_type) {
        this.acct_type = acct_type;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public long getAccountNumber() {
        return acct_num;
    }

    public int getCustomerId() {
        return cust_id;
    }

    public String getAccountType() {
        return acct_type;
    }
}