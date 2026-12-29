package com.cts.beans;

import org.springframework.beans.factory.annotation.Autowired;

public class Employee {
	private int id;
	private String name;
	private double salary;
	@Autowired
	private Address address;
	
	public Employee() {
	}
	
	public void display() {
		System.out.println("Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]");		
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}

	public Address getAddress() {
		return address;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	
	
}
