package com.week3day3.practice;

public class UseSynchronized {
	public static void main(String[] args) {
		Synchronized s = new Synchronized();
		
		Thread t1 = new Thread(() -> {
			s.withdraw(1000);
			s.withdraw(3000);
		});
		Thread t2 = new Thread(() -> {s.withdraw(2000);});
		
		t1.start();
		
//		try {
//			t1.join();
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
		
		t2.start();
	}
}
