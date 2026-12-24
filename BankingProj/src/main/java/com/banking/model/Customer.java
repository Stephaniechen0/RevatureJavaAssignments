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

	public Customer(String name, String email, String phone) {
		this(0, name, email, phone);
	}

	public int getCust_id() {
		return cust_id;
	}

	public void setCust_id(int cust_id) {
		this.cust_id = cust_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
}