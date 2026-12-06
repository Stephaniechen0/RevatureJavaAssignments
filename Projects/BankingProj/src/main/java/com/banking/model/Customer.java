package com.banking.model;

public class Customer {
	int cust_id;
	String name;
	String email;
	String phone;
	
	public Customer(int cust_id, String name, String email, String phone) {
	    this.cust_id = cust_id;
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