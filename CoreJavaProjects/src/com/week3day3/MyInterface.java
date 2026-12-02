package com.week3day3;

@FunctionalInterface
public interface MyInterface {
	// by default a public static final
	int count = 10;
	public double getInterestTotal();
//	public void display();
	default void display() {
		System.out.println("Default method in interface");
	}
	static void print() {
		System.out.println(count);
	}
}
