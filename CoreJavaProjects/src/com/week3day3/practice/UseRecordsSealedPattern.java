package com.week3day3.practice;

sealed interface Sob permits Bob {
	public void test();
}

record Bob(int a) implements Sob{
	@Override
	public void test()  {
		System.out.println("Test");
	}
}

public class UseRecordsSealedPattern {
	public static void main(String[] args) {
		Sob b = new Bob(0);
	
		if (b instanceof Bob a) {
			a.test();
		}
	}
	
}
