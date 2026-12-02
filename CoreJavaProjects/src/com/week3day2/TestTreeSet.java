package com.week3day2;


import java.util.TreeSet;

public class TestTreeSet {

	public static void main(String[] args) {
		TreeSet<Integer> tree = new TreeSet<>();
		tree.add(1);
		tree.add(2);
		tree.add(3);
		tree.add(4);

		System.out.println(tree);
		
		TreeSet<String> tree2 = new TreeSet<>();
		tree2.add("Hello");
		tree2.add("bello");
		tree2.add("sello");
		
		System.out.println(tree2);
	}
}
