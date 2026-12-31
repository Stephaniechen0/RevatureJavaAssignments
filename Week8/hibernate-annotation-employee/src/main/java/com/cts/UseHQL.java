package com.cts;

import org.hibernate.query.Query;

import java.util.List;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtil;

public class UseHQL {
	public static void main(String[] args) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			String hql = "FROM Employee"; 		// use class name
			Query<Employee> query = session.createQuery(hql, Employee.class);
			List<Employee> employees = query.list();
			
			System.out.println("Starting query.list():");
			
			for (Employee emp : employees) {
				System.out.println(emp);
			}
			
			int eId = 4;
			hql = "FROM Employee WHERE id = :eId";
			query = session.createQuery(hql, Employee.class);
			query.setParameter("eId", eId);
			Employee employee = query.uniqueResult();
			
			System.out.println("Finding id 4: " + employee);
			
			eId = 11;
			double eSalary = 90000.0;
			hql = "FROM Employee WHERE id = :eId AND salary = :eSalary";
			query = session.createQuery(hql, Employee.class);
			query.setParameter("eId", eId);
			query.setParameter("eSalary", eSalary);
			employee = query.uniqueResult();
			
			System.out.println("Finding id 11 with salary 90000.0: " + employee);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
	}
}
