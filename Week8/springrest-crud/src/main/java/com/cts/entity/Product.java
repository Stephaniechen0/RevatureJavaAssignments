package com.cts.entity;

public class Product {
	private int id;
	private String pName;
	private double price;
	
	public Product() {
		
	}
	
	public Product(int id, String pName, double price) {
		super();
		this.id = id;
		this.pName = pName;
		this.price = price;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPname() {
		return pName;
	}
	public void setPname(String pName) {
		this.pName = pName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	
}
