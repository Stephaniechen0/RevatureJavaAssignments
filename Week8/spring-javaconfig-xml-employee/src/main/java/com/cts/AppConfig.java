package com.cts;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cts.beans.Department;
import com.cts.beans.Employee;

@Configuration
public class AppConfig {
	@Bean
	public Employee emp1() {
		return new Employee(10, "Coffee", 8888);
	}
	
	@Bean
	public Employee emp2() {
		return new Employee(11, "Orange Juice", 8888);
	}
	
	@Bean
	public Employee emp3() {
		return new Employee(12, "Irish Cream", 8888);
	}
	
	@Bean
	public Department dpt1() {
		Department dep = new Department();
		dep.setId(0);
		dep.setName("Transportation");
		List<Employee> employees = Arrays.asList(emp1(), emp2(), emp3());
		dep.setEmployees(employees);
		return dep;
	}
}
