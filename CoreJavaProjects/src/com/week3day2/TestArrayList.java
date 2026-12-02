package com.week3day2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class TestArrayList {
	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		
		list.add("Item 1");
		list.add("Item 2");
		list.add("Item 3");
		list.add("Item 4");
		list.add("Item 5");
		list.add("Item 6");
		list.add("Item 2");
		System.out.println(list);
		
		System.out.println("\nList display: ");
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		for (String item : list) {
			System.out.println(item);
		}
		
		Iterator<String> iter = list.iterator();
		
		System.out.println("\nIterator display: ");
		while (iter.hasNext()) {
			System.out.println(iter.next());
		}
		
		System.out.println("\nList Iterator display: ");
		ListIterator<String> listIter = list.listIterator();
		while (listIter.hasNext()) {
			System.out.println(listIter.next());
		}
		
		while (listIter.hasPrevious()) {
			System.out.println(listIter.previous());
		}
		
		System.out.println("Size: " + list.size());
		System.out.println(list.contains("Item 7"));
		System.out.println(list.indexOf("Item 2"));
		System.out.println(list.lastIndexOf("Item 2"));
		
		list.add("5");
		
		List items = new ArrayList();
		items.add("Item");
		items.add(5);
		
		System.out.println("\nGenerics display: ");
		for (Object item : items) {
			System.out.println(item);
		}
		
		Iterator<String> iters = list.iterator();
		while (iters.hasNext()) {
			System.out.println(iters.next());
		}
		
	}
}
