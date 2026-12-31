package com.cts;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtil;

public class UseCriteria {
	public static void main(String[] args) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			// initialize criteriaBuilder, create query for employee class
			CriteriaBuilder cb = session.getCriteriaBuilder();
			CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
			
			// define where we are querying data from (table)
			Root<Employee> root = cq.from(Employee.class);
			cq.select(root);
			
			// execute query to get employees
			List<Employee> emps = session.createQuery(cq).getResultList();
			
			// stream employees and print
			emps.stream().forEach(System.out::println);
			System.out.println();
			
			/*
			 * Id 2 - 5
			 */
			
			cq = cb.createQuery(Employee.class);
			
			root = cq.from(Employee.class);
			cq.select(root);
			
			emps = session.createQuery(cq).setFirstResult(2).setMaxResults(5).getResultList();

			emps.stream().forEach(System.out::println);
			System.out.println();
			
			/*
			 * Order by Salary
			 */
			
			cq = cb.createQuery(Employee.class);
			
			root = cq.from(Employee.class);
			cq.select(root).orderBy(cb.asc(root.get("salary")));
			
			System.out.println("sorted by salary: ");
			
			emps = session.createQuery(cq).getResultList();
			
			// stream employees and print
			emps.stream().forEach(System.out::println);
			System.out.println();
			
			/*
			 * First name from employees only (projection)
			 */
			
			CriteriaQuery<String> cq1 = cb.createQuery(String.class);
			
			root = cq1.from(Employee.class);
			cq1.select(root.get("firstName"));
			
			System.out.println("first name only: ");
			
			List<String> emps1 = session.createQuery(cq1).getResultList();
			
			emps1.stream().forEach(System.out::println);
			System.out.println();
			
			/*
			 * Salaries > 90000
			 */
			
			cq = cb.createQuery(Employee.class);
			
			root = cq.from(Employee.class);
			
			Predicate condition = cb.gt(root.get("salary"), 90000);
			cq.select(root).where(condition);
			
			emps = session.createQuery(cq).getResultList();
			
			System.out.println("employees with salary > 90000: ");
			
			emps.stream().forEach(System.out::println);
			System.out.println();
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} finally {
			HibernateUtil.shutdown();
		}
	}
}
