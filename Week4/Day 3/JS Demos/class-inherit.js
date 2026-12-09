"use strict"

class Account {
    static bankName = "CitiBank";
    static numOfAccounts = 0;

    // balance is a private class field
    #balance;
    constructor(owner, initialBalance = 0) {
        this.owner = owner;
        this.#balance = initialBalance;
        Account.numOfAccounts++;
    }

    // getter
    get balance() {
        return this.#balance;
    }

    deposit(amount) {
        if (amount <= 0) {
            console.log("Invalid deposit amount");
        } else {
            console.log("Amount deposit successfully");
            this.#balance += amount;
        }
    }

    withdraw(amount) {
        if (amount <= 0) {
            console.log("Invalid withdrawal amount");
        } else if (amount > this.#balance) {
            console.log("Insufficient balance");
        } else {
            console.log("Amount withdrawal successfully");
            this.#balance += amount;
        }
    }

    displayDetails() {
        console.log(`Bank name: ${Account.bankName} | Account num: ${Account.numOfAccounts} | Balance: ${this.#balance}`)
    }
}

class SavingsAccount extends Account {
    // rate is a private class field
    #rate;
    constructor(owner, initialBalance = 0, initialRate) {
        super(owner, initialBalance);
        this.#rate = initialRate;
    }

    addInterest() {
        let interest = this.balance * this.#rate;
        this.deposit(interest);
        console.log(`Interest added: ${interest}`);
    }

    displayDetails() {
        super.displayDetails();
        console.log(`Interest rate: ${this.#rate}`);
    }
}

let savings = new SavingsAccount("steph", 100, 0.1 );
savings.displayDetails();