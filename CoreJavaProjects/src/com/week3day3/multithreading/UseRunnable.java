package com.week3day3.multithreading;

public class UseRunnable {

	public static void main(String[] args) {
		Thread t1 = new Thread(new MyRunnable(), "Task 1");
		Thread t2 = new Thread(new MyRunnable(), "Task 2");
		
		t1.start();
		try {
			t1.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		t2.start();
	}
}
