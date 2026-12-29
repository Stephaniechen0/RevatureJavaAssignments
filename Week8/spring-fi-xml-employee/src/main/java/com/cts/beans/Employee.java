package com.cts.beans;

import org.springframework.beans.factory.annotation.Autowired;

public class Employee {
	private final int id;
	private final String name;
	private final double salary;
	@Autowired
	private final Address address;
	
	public Employee(int id, String name, double salary, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.address = address;
	}
	
	public void display() {
		System.out.println("Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]");		
	}
	
}
