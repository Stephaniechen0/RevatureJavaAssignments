package com.cts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.cts.entity.Product;
import com.cts.repository.ProductRepository;

@Service
public class ProductService implements IProductService {
	
	final ProductRepository productRepository;
	final Environment environment;

	public ProductService(ProductRepository productRepository, Environment environment) {
		super();
		this.productRepository = productRepository;
		this.environment = environment;
	}

	@Override
	public List<Product> getAllProducts() {
		System.out.println("Application Name: " + environment.getProperty("spring.application.name"));
		return this.productRepository.loadProducts();
	}

	@Override
	public Optional<Product> getProductById(int id) {
		return this.productRepository.getProductById(id);
	}

	@Override
	public Product createProduct(Product product) {
		return this.productRepository.saveProduct(product);
	}
	
}
