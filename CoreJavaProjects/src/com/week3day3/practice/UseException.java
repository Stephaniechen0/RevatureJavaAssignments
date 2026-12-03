package com.week3day3.practice;

public class UseException {

	public static void main(String[] args) throws MyException {
		int age = 5;
		
		if (age > 0) {
			throw new MyException("Age > 0.");
		} else {
			System.out.println("Age <= 0.");
		}

	}
	
	static int testMethod() throws MyException {
		int age = 1; 
		
		if (age > 0) {
			throw new MyException("Age > 0.");
		} else {
			return 0;
		}
	}

}
