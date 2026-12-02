package com.week3day3;

public class UseInterface implements MyInterface, YourInterface {
	public static void main(String[] args) {
		UseInterface ui = new UseInterface();
		System.out.println(ui.getInterestTotal());
		ui.display();
//		ui.count += 10;
//		System.out.println(ui.count);
		MyInterface.print();
		ui.printInterest();
	}
	
	@Override
	public double getInterestTotal() {
		return 5.5;	
	}

	@Override
	public void display() {
		System.out.println("Welcome to CitiBank");
	}

	@Override
	public void printInterest() {
		System.out.println("5.5%");
		
	}
	
}
