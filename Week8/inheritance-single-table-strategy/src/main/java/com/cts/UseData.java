package com.cts;

import java.math.BigDecimal;

import com.cts.entity.Employee;
import com.cts.entity.Person;
import com.cts.entity.Student;
import com.cts.util.JPAUtil;

import jakarta.persistence.EntityManager;

public class UseData {
	public static void main(String[] args) {
		EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
		Person person = new Person();
		person.setName("Bob");
		person.setGender("Male");
		
		Employee employee = new Employee();
		employee.setSalary(5000.0);
		employee.setDeptName("HR");
		employee.setBonus(BigDecimal.valueOf(50));
		employee.setEmail("email");
		employee.setGender("female");
		employee.setName("Bella");
		
		Student student = new Student();
		student.setSchoolName("Best");
		student.setFee(123.123f);
		student.setSectionName("Section 1");
		student.setName("Rob");
		student.setGender("Male");
		
		em.getTransaction().begin();
		em.persist(person);
		em.persist(employee);
		em.persist(student);
		em.getTransaction().commit();
		
		em.close();
		
	}
}
