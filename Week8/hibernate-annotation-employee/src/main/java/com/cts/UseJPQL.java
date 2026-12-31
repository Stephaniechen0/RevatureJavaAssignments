package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.cts.persistence.HibernateUtil;

public class UseJPQL {

	public static void main(String[] args) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			/*
			 * select using id
			 */
			
			String jpql = "SELECT e FROM Employee e WHERE e.id = :id";
			
			Query<Employee> query = session.createQuery(jpql, Employee.class);
			query.setParameter("id", 2);
			
			Employee emp = (Employee) query.getSingleResult();
			System.out.println(emp);
			
			/*
			 * salary > 90000
			 */
			String jpql1 = "SELECT e FROM Employee e WHERE e.salary > :salary";
			query = session.createQuery(jpql1, Employee.class);
			query.setParameter("salary", 90000.0);
			
			List<Employee> emps = query.getResultList();
			emps.stream().forEach(System.out::println);

		}
	}

}
