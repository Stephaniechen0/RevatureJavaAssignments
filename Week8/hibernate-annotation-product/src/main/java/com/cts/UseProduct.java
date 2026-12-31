package com.cts;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.cts.persistence.HibernateUtil;

public class UseProduct {
	public static void main(String[] args) {
		createProduct();
//		getAllProduct();
//		getByProductId(1);
//		updateProductById(1);
//		deleteProductById(1);
	}
	
	public static void createProduct() {
		Transaction transaction = null;
		
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			
			try {
				Product prod = new Product("Laptop", 90000.0);
			
			session.persist(prod);
			transaction.commit();
			
			System.out.println("Product inserted successfully.");
			} catch (Exception e) {
				if (transaction != null && transaction.isActive()) {
					transaction.rollback();
				}
				System.out.println(e.getMessage());
			}
		}		
	}
	
	public static List<Product> getAllProducts() {	
		List<Product> prods = new ArrayList<>();
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			// HQL query references POJO directly
			prods = session.createQuery("From Product", Product.class).list();
			for (final Product p : prods) {
				System.out.println(p);
			}
		} catch (Exception e) {
				System.out.println(e.getMessage());			
		}
		return prods;		
	}
	
	public static Product getByProductId(int id) {
		Product prod = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			prod = session.get(Product.class, id);		
			System.out.println(prod);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return prod;
	}
	
	public static void updateProductById(int id) {
		Transaction transaction = null;
		
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			
			Product prod = session.get(Product.class, id);
			prod.setName("Computer");
			prod.setPrice(prod.getPrice() + 1000);
			
			transaction.commit();
			
			System.out.println("Product updated.");

			for (final Product p : getAllProducts()) {
				System.out.println(p);
			}
		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			System.out.println(e.getMessage());
		}		
	}	
	
	public static void deleteProductById(int id) {
		Transaction transaction = null;
		
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			
			Product prod = session.get(Product.class, id);
			session.remove(prod);
			
			transaction.commit();
			
			System.out.println("Product deleted.");

			getAllProducts();
		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			System.out.println(e.getMessage());
		}		
	}
}
