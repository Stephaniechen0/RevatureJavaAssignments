package com.banking.model;

import java.util.concurrent.atomic.AtomicInteger;

public class Customer {
	private static final AtomicInteger new_id = new AtomicInteger(0);
	int cust_id;
	String name;
	String email;
	String phone;
	
	public Customer(String name, String email, String phone) {
		this.cust_id = new_id.getAndIncrement();
		this.name = name;
		this.email = email;
		this.phone = phone;
	}

	public int getCust_id() {
		return cust_id;
	}

	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}
}