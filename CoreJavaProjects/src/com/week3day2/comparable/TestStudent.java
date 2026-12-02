package com.week3day2.comparable;

import java.util.ArrayList;
import java.util.Collections;

public class TestStudent {

	public static void main(String[] args) {
		ArrayList<Student> list = new ArrayList<>();
		list.add(new Student(1, "Alice", 16));
		list.add(new Student(2, "Bob", 15));
		list.add(new Student(3, "Charles", 17));
		
		Collections.sort(list);
		
		for (Student student : list) {
			System.out.println(student);
		}
	}

}
