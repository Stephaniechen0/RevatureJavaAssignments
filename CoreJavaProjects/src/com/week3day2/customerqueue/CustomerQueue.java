package com.week3day2.customerqueue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Customer {
	private int id;
	private String name;
	private String address;
	private String phoneNumber;
	private int requestNumber;

	public Customer(int id, String name, String address,
	                String phoneNumber, int requestNumber) {
		this.id = id;
		this.name = name;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.requestNumber = requestNumber;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getAddress() {
		return address;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public int getRequestNumber() {
		return requestNumber;
	}

	@Override
	public String toString() {
		return "Customer ID: " + id
				+ "\nName: " + name
				+ "\nAddress: " + address
				+ "\nPhone Number: " + phoneNumber
				+ "\nRequest Number: " + requestNumber;
	}
}

public class CustomerQueue {

	private Queue<Customer> customerQueue = new LinkedList<>();

	public void addCustomer(Customer customer) {
		customerQueue.offer(customer);
		System.out.println("Customer added to the queue.");
	}

	public void processNextCustomer() {
		Customer customer = customerQueue.poll();

		if (customer == null) {
			System.out.println("No customers in the queue.");
		} else {
			System.out.println("\nProcessing customer:");
			System.out.println(customer);
		}
	}

	public void displayQueue() {
		if (customerQueue.isEmpty()) {
			System.out.println("The customer queue is empty.");
			return;
		}

		System.out.println("\nCustomers waiting:");
		for (Customer customer : customerQueue) {
			System.out.println("Customer ID: " + customer.getId()
					+ ", Name: " + customer.getName()
					+ ", Request Number: " + customer.getRequestNumber());
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		CustomerQueue queue = new CustomerQueue();

		queue.addCustomer(new Customer(101, "Alice", "Delhi",
				"9876543210", 1));
		queue.addCustomer(new Customer(102, "Bob", "Mumbai",
				"9123456780", 2));
		queue.addCustomer(new Customer(101, "Job", "Delhi",
				"9876543210", 1));
		queue.addCustomer(new Customer(102, "Malice", "Mumbai",
				"9123456780", 2));
		queue.addCustomer(new Customer(101, "Joe", "Delhi",
				"9876543210", 1));
		queue.addCustomer(new Customer(102, "Corn on the Cob", "Mumbai",
				"9123456780", 2));

		queue.displayQueue();

		queue.processNextCustomer();
		queue.processNextCustomer();
		queue.processNextCustomer();

		scanner.close();
	}
}
