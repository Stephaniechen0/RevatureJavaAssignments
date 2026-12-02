package com.week3day2;

import java.util.ArrayDeque;
import java.util.Deque;

public class TestDeque {

	public static void main(String[] args) {
		Deque<Integer> deque = new ArrayDeque<>();
		deque.addLast(10);
		deque.addLast(20);
		deque.addLast(30);
		deque.addLast(40);
		System.out.println(deque);
		deque.addLast(5);
		deque.addLast(50);
		System.out.println(deque);
		
		System.out.println(deque.peekFirst());
		System.out.println(deque);
		System.out.println(deque.peekLast());
		System.out.println(deque);
	}

}
