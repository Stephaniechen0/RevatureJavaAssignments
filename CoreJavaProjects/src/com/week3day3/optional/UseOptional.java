package com.week3day3.optional;

import java.util.Optional;

public class UseOptional {

	public static void main(String[] args) {
		Optional<String> name = Optional.of("Russia");
		System.out.println(name);
		System.out.println(name.get());
		System.out.println(name.isPresent());
		
		Optional<String> emptyBox = Optional.empty();
		System.out.println(name.isPresent());
		System.out.println(name.isEmpty());
		
		String city = null;
		Optional<String> cityOptional = Optional.ofNullable(city);
		System.out.println(cityOptional);
		
		System.out.println(cityOptional.orElse("Unknown"));
		
	}

}
