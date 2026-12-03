package com.week3day3.practice;

import java.util.concurrent.locks.*;

public class Synchronized {
	private double balance = 10000;
	private Lock lock = new ReentrantLock();
	
	public synchronized void withdraw(double amount) {
		lock.lock();
		System.out.println("Locked");
		
		try {
			System.out.println("Current balance: " + balance);
			double newBalance = balance - amount;
	//		try {
	//			Thread.sleep(500);
	//		} catch (InterruptedException e) {
	//			e.printStackTrace();
	//		}
			System.out.println(balance + " - " + amount + " = " + newBalance);
			balance = newBalance;
		} finally {
			lock.unlock();
			System.out.println("Unlocked");
		}
	}
}
