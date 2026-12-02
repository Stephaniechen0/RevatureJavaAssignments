package com.week3day2.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class TestStudentCompare {

	public static void main(String[] args) {
		ArrayList<Student> students = new ArrayList<>();
		students.add(new Student(1, "Alice", 16));
		students.add(new Student(2, "Bob", 15));
		students.add(new Student(3, "Charles", 17));
		
		Collections.sort(students, new AgeComparator());
		
		Iterator<Student> it = students.iterator();
		while (it.hasNext()) {
			System.out.println(it.next());
		}
		
	}

}
