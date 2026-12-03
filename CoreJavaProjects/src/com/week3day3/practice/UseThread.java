package com.week3day3.practice;

public class UseThread {

	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		MyThread t2 = new MyThread();
		
		t1.start();
		
//		while (t1.getState() != Thread.State.TIMED_WAITING) {
//			try {
//        		Thread.sleep(10);
//        	} catch (InterruptedException e) {
//        		e.printStackTrace();
//        	}	
//		}
//		
//		System.out.println("While thread is sleeping: " + t1.getState());
		
		try {
			t1.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		t2.start();
	}

}
