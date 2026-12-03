package com.week3day3.practice;

import java.util.List;
import java.util.ArrayList;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;
import java.util.Set;
import java.util.HashSet;
import java.util.Stack;
import java.util.TreeSet;
import java.util.Map;
import java.util.HashMap;

public class UseCollections {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();
		a.add(1);
		a.add(2);
		System.out.print("List + ArrayList: ");
		a.stream().forEach(s -> System.out.print(s));
		System.out.println();
		
		Deque<String> b = new ArrayDeque<>();
		b.addLast("Yello");
		b.addFirst("Hello");
		System.out.print("Deque + ArrayDeque: " + b.getFirst());
		System.out.println(b.peekLast());
		
		List<Integer> c = new LinkedList<>();
		c.add(1);
		c.add(2);
		ListIterator<Integer> listIter = c.listIterator();
		System.out.print("LinkedList + ListIterator: ");
		while (listIter.hasNext()) {
			System.out.print(listIter.next());
		}
		while (listIter.hasPrevious()) {
			System.out.print(listIter.previous());
		}
		System.out.println();
		
		Queue<Integer> d = new LinkedList<>();
		d.add(3);
		d.add(4);
		d.add(5);
		System.out.println("\nQueue:");
		System.out.print("peek: " + d.peek() + " -> ");
		System.out.println(d);
		System.out.print("poll: " + d.poll() + " -> ");
		System.out.println(d);
		System.out.print("remove: " + d.remove() + " -> ");
		System.out.println(d);
		System.out.println();
		
		Set<String> e = new HashSet<>();
		e.add("a");
		e.add("b");
		e.add("a");
		System.out.println("Set + HashSet: " + e);
		System.out.print("contains -> ");
		if (e.contains("a")) {
			System.out.println("A is here.");
		}
		Set<String> e2 = new HashSet<>();
		e2.addAll(e);
		System.out.println("addAll -> " + e);
		System.out.println();
		
		Stack<Integer> f = new Stack<>();
		f.push(10);
		f.push(40);
		f.push(30);
		System.out.println("Stack: " + f);
		System.out.println("pop: " + f.pop() + " -> " + f);
		System.out.println();
		
		TreeSet<Integer> g = new TreeSet<>();
		g.add(1);
		g.add(4);
		g.add(1);
		g.add(2);
		System.out.println("TreeSet: " + g);
		TreeSet<Integer> g2 = new TreeSet<>();
		g2.addAll(g);
		System.out.println("addAll ->" + g2);
		System.out.println();
		
		Map<Integer, String> h = new HashMap<>();
		h.put(0, "A");
		h.put(0, "B");
		h.put(1, "C");
		h.put(2, "D");
		System.out.println("Map + HashMap: " + h);
		if (h.containsKey(0)) {
			System.out.println("Contains key 0.");
		}
		if (!h.containsValue("A")) {
			System.out.println("Doesn't contain value A.");
		}
		h.remove(2, "D");
		System.out.println("Missing key: " + h.getOrDefault(3, "Default"));
		System.out.println("Found key: " + h.getOrDefault(1, "Default"));
		System.out.println();
		
		if (!a.isEmpty() || a.isEmpty() ) {
			System.out.println("A is not empty.");
		}
		System.out.println("Size of A: " + a.size());
	}

}
