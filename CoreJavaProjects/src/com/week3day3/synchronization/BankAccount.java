package com.week3day3.synchronization;

public class BankAccount {
	private int balance = 100000;
	
	public synchronized void deposit(int amount)	{
		System.out.println(Thread.currentThread().getName() + ": " + amount);
		int newB = balance + amount;
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		balance = newB;
		System.out.println(newB);
	}
	
	public synchronized void withdraw(int amount)	{
		System.out.println(Thread.currentThread().getName() + ": " + amount);
		int newB = amount > balance ? 0 : balance - amount;
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		balance = newB;
		System.out.println(newB);
	}

	public synchronized void checkBalance() {
		System.out.println(balance);		
	}
	
	
}
