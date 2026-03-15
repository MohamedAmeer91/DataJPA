package com.example.DataJPA.service;

import org.springframework.stereotype.Service;

import com.example.DataJPA.entity.Product;
import com.example.DataJPA.repository.ProductRepository;
import java.util.List;

@Service
public class ProductService {
	
	private final ProductRepository repo;
	public ProductService(ProductRepository repo) {
		// TODO Auto-generated constructor stub
		this.repo = repo;
	}
	                
	
//	public Product createProduct() {
//		Product product = new Product();
//		product.setName("Laptop");
//		product.setPrice(1000);
//		product.setDescription("High end laptop");
//		repo.save(product);
//		
//		return product;
//	}
	
	public String createProduct(Product product) {
		repo.save(product);
		return "Product created Successfully";
	}
	
	public List<Product> getAlllProducts(){
		
		return repo.findAll();
		
	}

}
