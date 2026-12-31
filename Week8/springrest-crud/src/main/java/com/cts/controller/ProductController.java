package com.cts.controller;

import java.util.List;

//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.entity.Product;
import com.cts.exception.ResourceNotFoundException;
import com.cts.service.ProductService;

// handle HTTP requests, return view (HTML pages)
//@Controller

// handle HTTP requests, return data directly (JSON, text)
@RequestMapping("/api")
@RestController
public class ProductController {
	final ProductService productService;

	ProductController(ProductService productService) {
		this.productService = productService;
	}

	// GET requests to /hello will be handled by this method
	@GetMapping("/hello")
	public String printHello() {
		return "Hello, Spring!";
	}
	
	@GetMapping("/products")
//	@GetMapping(
//		    path = "/products", 
//		    produces = { MediaType.APPLICATION_XML_VALUE }
//		    )
	public List<Product> printProducts() {
		return this.productService.getAllProducts();
	}
	
	
	
	@GetMapping("/products/{id}")
	public Product printProductById(@PathVariable int id) throws ResourceNotFoundException{
		return this.productService.getProductById(id).orElseThrow(
				() -> new ResourceNotFoundException("The requested product ID " + id + " is not available.")
				);
	}
	
	// makes POST request to /products with JSON body containing product
	@PostMapping("/products")
	public Product addProduct(Product product) {
		return this.productService.createProduct(product);
	}
}
