package com.cts.beans;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.DisposableBean;

public class Employee implements InitializingBean, DisposableBean {
	private int id;
	private String name;
	private double salary;
	
	public Employee() {
	}
	
	public void display() {
		System.out.println("Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]");		
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@PostConstruct
	public void myInitMethod() {
		// called after property set
		// called before custom init method, before bean is ready to use
		System.out.println("Initialize bean.");
	}
	
	@PreDestroy
	public void myDestroyMethod() {
		System.out.println("PreD bean.");
	}
	
	@Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("After Property Set");
    }

    // Destruction callback
    @Override
    public void destroy() throws Exception {
        System.out.println("Close all Connection");
    }
	
	
	
}
