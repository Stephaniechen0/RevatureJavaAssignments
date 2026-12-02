package com.week3day3.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UseStream {

	public static void main(String[] args) {
		ArrayList<String> memberName = new ArrayList<>();
		memberName.add("Martha");
		memberName.add("Mob");
		memberName.add("Marlo");
		memberName.add("asdf");
		memberName.add("asdfwewewewe");
		memberName.add("Mob");
		memberName.add("Marlo");
		
		memberName.stream()
		.filter(s -> s.startsWith("M"))
		.map(String::toUpperCase)
//		.forEach(s -> System.out.println(s));
		.sorted()
		.forEach(System.out::println);
		
		List<String> res = memberName.stream()
				.sorted()
				.map(String::toUpperCase)
				.collect(Collectors.toList());
		System.out.println(res);
		System.out.println();
		
		boolean anyMatch = memberName.stream().anyMatch(s -> s.startsWith("Mar"));
		System.out.println(anyMatch);
		boolean allMatch = memberName.stream().allMatch(s -> s.startsWith("Mar"));
		System.out.println(allMatch);
		System.out.println();
				
		long total = memberName.stream().filter(s -> s.startsWith("a")).count();
		System.out.println(total);
		System.out.println();
		
		memberName.stream().distinct().forEach(s -> System.out.println(s));
		System.out.println();
		memberName.stream().limit(2).forEach(s -> System.out.println(s));
		System.out.println();
		memberName.stream().skip(3).limit(2).forEach(s -> System.out.println(s));
		System.out.println();
	}

}
