package com.week3day2.comparator;

public class Student {
	int id;
	String name;
	int age;
	
	public Student(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	
	@Override
	public String toString() {
        return "Student [ " + id + " " + name + " " + age + " ]";
    }
}
