package com.week3day3.multithreading;

public class UseThread {

	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		MyThread t2 = new MyThread();
		
		t1.setName("Thread 1");
		t2.setName("Thread 2");
		
		t1.start();
		
		// Wait until the thread enters TIMED_WAITING
        while (t1.getState() != Thread.State.TIMED_WAITING) {
        	try {
        		Thread.sleep(10);
        	} catch (InterruptedException e) {
        		e.printStackTrace();
        	}
        }
        
        // TIMED_WAITING state
        System.out.println("While thread is sleeping: " + t1.getState());
        
		try {
			t1.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		t2.start();
	}
}
