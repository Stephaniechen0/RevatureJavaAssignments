package com.week3day3.practice;

public class UseLambdaInterface {

	public static void main(String[] args) {
		MyLambdaInterface l = (a, b) -> {System.out.println(a - b);};
		l.sub(4, 2);

	}

}
