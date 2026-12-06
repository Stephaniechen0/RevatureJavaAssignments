
package com.banking.model;

import java.sql.Timestamp;

public class Transaction {

    int transID;
    long accountNumber;
    String transType;
    double amount;
    Timestamp transactionDate;

    public Transaction(int transID, long accountNumber, String transType,
            double amount, Timestamp transactionDate) {

        this.transID = transID;
        this.accountNumber = accountNumber;
        this.transType = transType;
        this.amount = amount;
        this.transactionDate = transactionDate;
    }

    public int getTransID() {
        return transID;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getTransType() {
        return transType;
    }

    public double getAmount() {
        return amount;
    }

    public Timestamp getTransactionDate() {
        return transactionDate;
    }

    @Override
    public String toString() {
        return "Transaction ID: " + transID +
               "\nAccount Number: " + accountNumber +
               "\nType: " + transType +
               "\nAmount: $" + amount +
               "\nDate: " + transactionDate;
    }
}
