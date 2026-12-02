package com.week3day2;

import java.util.HashMap;
import java.util.Map;

public class TestPhoneBook {

	public static void main(String[] args) {
		Map<String, String> phone = new HashMap<>();
		phone.put("Alice", "123123123");
		phone.put("Bob", "123123123");
		phone.put("Charles", "123123123");
		phone.put("Douglas", "123123123");
		
		System.out.println("Bob's number is " + phone.get("Bob"));
		if (phone.containsKey("Ethan")) {
			System.out.println("Ethan's number is " + phone.get("Bob"));
		} else {
			System.out.println("Entry DNE.");
		}
		if (phone.containsKey("Charles")) {
			System.out.println("Charles's number is " + phone.get("Bob"));
		} else {
			System.out.println("Entry DNE.");
		}
		
		for (String key : phone.keySet()) {
			System.out.println(key);
		}
		for (String val : phone.values()) {
			System.out.println(val);
		}
		for (Map.Entry<String, String> entry : phone.entrySet()) {
			System.out.println(entry);
		}

	}

}
