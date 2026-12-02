package com.week3day2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestArrayAI {

	public static void main(String[] args) {
		// List stores an ordered collection and allows access to elements by index.
		List<Float> scores = new ArrayList<>();
		scores.add(85.5f);
		scores.add(90.0f);
		scores.add(78.75f);
		scores.add(92.5f);

		// 1. Using an enhanced for loop
		System.out.println("Enhanced for loop:");
		for (Float score : scores) {
			System.out.println(score);
		}

		// 2. Using an index-based for loop
		System.out.println("\nIndex-based for loop:");
		for (int i = 0; i < scores.size(); i++) {
			System.out.println(scores.get(i));
		}

		// 3. Using an Iterator
		// An Iterator traverses elements from first to last without using indexes.
		System.out.println("\nIterator:");
		Iterator<Float> iterator = scores.iterator();
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}

		// 4. Using ListIterator
		// A ListIterator provides more flexible traversal:
		// it can move forward or backward and access or modify elements by index.
		System.out.println("\nListIterator:");
		Iterator<Float> listIterator = scores.iterator();
		while (listIterator.hasNext()) {
			System.out.println(listIterator.next());
		}

		// 5. Using forEach
		System.out.println("\nforEach:");
		scores.forEach(score -> System.out.println(score));

		// 6. Using forEachRemaining
		System.out.println("\nforEachRemaining:");
		scores.iterator().forEachRemaining(score -> System.out.println(score));
	}
}
