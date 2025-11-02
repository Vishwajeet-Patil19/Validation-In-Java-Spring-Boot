package com.jeet.ValidationExample.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jeet.ValidationExample.model.Product;
import com.jeet.ValidationExample.repository.ProductRepository;

import jakarta.validation.Valid;

@Service
public class ProductService {
	
	@Autowired
	ProductRepository repo;

	public Product addProduct(@Valid Product product) {
		return repo.save(product);
	}

}
