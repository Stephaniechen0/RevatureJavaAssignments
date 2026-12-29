package com.cts;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.cts.beans.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
		
		Employee e1 = context.getBean("emp1", Employee.class);
		e1.display();
		System.out.println(e1);
		
		Employee e2 = context.getBean("emp2", Employee.class);
		e2.display();
		System.out.println(e2);
		
		context.close();
		
		
	}

}
