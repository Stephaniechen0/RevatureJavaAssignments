package com.week3day2;

import java.util.HashSet;
import java.util.Set;

public class TestSet {

	public static void main(String[] args) {
		Set<String> set = new HashSet<>();
		set.add("Item 1");
		set.add("Item 2");
		set.add("Item 3");
		set.add("Item 4");
		set.add("Item 5");
		set.add("Item 6");
		set.add("Item 2");
		
		System.out.println(set);
		
		set.add("Item 1");
		
		System.out.println(set);
		
		Set<String> set1 = new HashSet<>();
		set.add("Item 1");
		set.add("Item 2");
		set.add("Item 3");
		
		set.addAll(set1);
		
		System.out.println(set);
		System.out.println(set1);
		
		
	}

}
