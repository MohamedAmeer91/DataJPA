
package com.example.DataJPA.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.DataJPA.entity.Product;
import com.example.DataJPA.service.ProductService;

@RestController
public class ProduuctController {
	
	@Autowired
	private ProductService service;
	
	@GetMapping("/products")
	public List<Product> getAllProducts(){
		
		return service.getAlllProducts();
	}
	
	@PostMapping("/products")
	public String createProduct(@RequestBody Product product) {
		return service.createProduct(product);
	}

}
