package com.banking.model;

import java.sql.Timestamp;
import java.math.BigDecimal;

public class Transaction {

    int transID;
    long accountNumber;
    String transType;
    BigDecimal amount;
    Timestamp transactionDate;
    String transactionReference;

    public Transaction(int transID, long accountNumber, String transType, BigDecimal amount, Timestamp transactionDate) {
        this(transID, accountNumber, transType, amount, transactionDate, null);
    }

    public Transaction(int transID, long accountNumber, String transType, BigDecimal amount,
                       Timestamp transactionDate, String transactionReference) {
        this.transID = transID;
        this.accountNumber = accountNumber;
        this.transType = transType;
        this.amount = amount;
        this.transactionDate = transactionDate;
        this.transactionReference = transactionReference;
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

    public BigDecimal getAmount() {
        return amount;
    }

    public Timestamp getTransactionDate() {
        return transactionDate;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    @Override
    public String toString() {
        String result = "Transaction ID: " + transID +
                        "\nAccount Number: " + accountNumber +
                        "\nType: " + transType +
                        "\nAmount: $" + amount +
                        "\nDate: " + transactionDate;

        if (transactionReference != null && !transactionReference.trim().isEmpty()) {
            result += "\nReference: " + transactionReference;
        }

        return result;
    }
}