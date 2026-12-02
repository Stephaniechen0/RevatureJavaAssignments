package com.week3day3.lambda.person;

import java.util.Arrays;
import java.util.List;

public class UsePerson {

	public static void main(String[] args) {
		List<Person> personList= Arrays.asList(
		new Person(" Sams","DSouza",21),
		new Person(" Marry","James",22),
		new Person(" Maggi","Rouf",23));
		
		for (Person p : personList) {
			System.out.println(p);
		}
		personList.forEach(x -> {System.out.println(x.getFirstName() + ", " + x.getAge());});

	}

}
