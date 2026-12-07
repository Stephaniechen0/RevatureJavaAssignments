package com.week4day1;

public class Singleton {
	private static Singleton instance;
	
	// private constructor prevents object creation outside class
	private Singleton() {
		System.out.println("Singleton created.");
	}
	
	// static members can use static methods
	public static Singleton getInstance() {
		// if it doesn't exist yet, create and return
		if (instance == null) {
			instance = new Singleton();
		}
		return instance;
	}
	
	public static void display() {
		System.out.println("Hello from singleton");
	}
}
