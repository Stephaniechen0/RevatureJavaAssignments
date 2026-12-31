package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;

import com.cts.persistence.HibernateUtil;

public class UseNativeQuery {
	public static void insert() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {/*
			 * insert into Employee3
			 */
			Transaction t = session.beginTransaction();
			
			String sql = "INSERT INTO Employee3 (firstName, lastName, salary) VALUES(:eFirstName, :eLastName, :eSalary)";
	        NativeQuery<?> nq1 = session.createNativeQuery(sql);
			
			nq1.setParameter("eFirstName", "yippee");
			nq1.setParameter("eLastName", "pippee");
			nq1.setParameter("eSalary", 90.01);
			
			int result = nq1.executeUpdate();
			t.commit();
			
			System.out.println("Inserting into employees " + result + " row(s)." );
			getEmp();
	
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public static void getEmp() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			/*
			 * get all from Employee3
			 */
			String sql = "SELECT * FROM Employee3";
			NativeQuery<Employee> nq = session.createNativeQuery(sql, Employee.class);
			
			List<Employee> emps = nq.getResultList();
			
			emps.stream().forEach(System.out::println);
			System.out.println();			
		}
	}
	
	public static void main(String[] args) {
		getEmp();
		insert();

	}

}
