package com.cts;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.beans.Department;
import com.cts.beans.Product;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		Department d1 = context.getBean("dpt1", Department.class);
		System.out.println(d1.display());
		
		ApplicationContext con = new ClassPathXmlApplicationContext("applicationContext.xml");
		
		Product p1 = con.getBean("p1", Product.class);
		System.out.println(p1.display());
	}

}
