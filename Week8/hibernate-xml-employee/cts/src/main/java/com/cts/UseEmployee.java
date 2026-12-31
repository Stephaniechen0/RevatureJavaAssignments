package com.cts;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.cts.persistence.HibernateUtil;

public class UseEmployee {
	public static void main(String[] args) {
//		createEmployee();
//		getAllEmployees();
//		getByEmployeeId(1);
//		updateEmployeeById(1);
//		deleteEmployeeById(1);
	}
	
	public static void createEmployee() {
		Transaction transaction = null;
		
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			
			try {
				Employee emp = new Employee("first", "last", 90000.0);
			
			session.persist(emp);
			transaction.commit();
			
			System.out.println("Employee inserted successfully.");
			} catch (Exception e) {
				if (transaction != null && transaction.isActive()) {
					transaction.rollback();
				}
				System.out.println(e.getMessage());
			}
			
		}		
	}
	
	public static List<Employee> getAllEmployees() {	
		List<Employee> employees = new ArrayList<>();
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			// HQL query references POJO directly
			employees = session.createQuery("From Employee", Employee.class).list();
			for (final Employee e : employees) {
				System.out.println(e);
			}
		} catch (Exception e) {
				System.out.println(e.getMessage());			
		}
		return employees;		
	}
	
	public static Employee getByEmployeeId(int id) {
		Employee emp = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			emp = session.get(Employee.class, id);		
			System.out.println(emp);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return emp;
	}
	
	public static void updateEmployeeById(int id) {
		Transaction transaction = null;
		
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			
			Employee emp = session.get(Employee.class, id);
			emp.setFirstName("newFirst");
			emp.setLastName("newLast");
			emp.setSalary(emp.getSalary() + 1000);
			
			transaction.commit();
			
			System.out.println("Employee updated.");

			for (final Employee e : getAllEmployees()) {
				System.out.println(e);
			}

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			System.out.println(e.getMessage());
		}		
	}	
	
	public static void deleteEmployeeById(int id) {
		Transaction transaction = null;
		
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			
			Employee emp = session.get(Employee.class, id);
			session.remove(emp);
			
			transaction.commit();
			
			System.out.println("Employee deleted.");

			getAllEmployees();
		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			System.out.println(e.getMessage());
		}		
	}
}
