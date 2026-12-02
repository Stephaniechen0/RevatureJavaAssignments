package com.week3day2.comparable;

public class Student implements Comparable<Student>{
	private int id;
	private String name;
	private int age;
	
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

	@Override
	public int compareTo(Student o) {
		if (this.age == o.age) return 0;
		else if (this.age > o.age) return 1;
		else return -1;
	}
}
