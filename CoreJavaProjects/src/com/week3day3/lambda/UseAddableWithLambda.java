package com.week3day3.lambda;

import java.util.ArrayList;

public class UseAddableWithLambda {
	public static void main(String[] args) {
		Addable ad1 = (a, b) -> a + b;
		System.out.println(ad1.add(0,  2));
		
		Addable ad2 = (int a, int b) -> {return (a + b);};
		System.out.println(ad1.add(1, 2));
		
		ArrayList<String> strArray = new ArrayList<>();
		strArray.add("1");
		strArray.add("2");
		strArray.add("3");
		
		strArray.forEach(x -> {System.out.print(x + " ");});
	}
}
