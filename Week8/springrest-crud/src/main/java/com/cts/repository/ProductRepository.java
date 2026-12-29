package com.cts.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.cts.entity.Product;

@Repository
public class ProductRepository {
	private static final List<Product> products = new ArrayList<Product>();
	
//	public List<Product> loadProducts() {
//		products.add(new Product(1, "Laptop", 1200));
//		products.add(new Product(2, "Phone", 1000));
//		products.add(new Product(3, "Banana", 2));
//		return products;
//	}
	
	static {
		products.add(new Product(1, "Laptop", 1200));
		products.add(new Product(2, "Phone", 1000));
		products.add(new Product(3, "Banana", 2));
	}
	
	public List<Product> loadProducts() {
		return new ArrayList<Product>(products);
	}
	
	public Optional<Product> getProductById(int id) {
//		loadProducts();
		return products.stream()
				.filter(x -> x.getId() == id)
				.findFirst()
				.map(p -> new Product(p.getId(), p.getPname(), p.getPrice()));
	}
	
	public Product saveProduct(Product product) {
		products.add(product);
		return product;
	}
}
