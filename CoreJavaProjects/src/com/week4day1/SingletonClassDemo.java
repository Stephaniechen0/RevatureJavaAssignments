package com.week4day1;

public class SingletonClassDemo {

	public static void main(String[] args) {
//		Singleton obj1 = new Singleton();
		Singleton obj1 = Singleton.getInstance();
		
		Singleton obj2 = obj1;
		
		System.out.println(obj1);
		System.out.println(obj2);
	}

}
