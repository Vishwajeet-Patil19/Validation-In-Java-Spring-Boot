package com.jeet.ValidationExample.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jeet.ValidationExample.model.Product;
import com.jeet.ValidationExample.service.ProductService;

import jakarta.validation.Valid;

@RestController
public class ProductController {
	
	@Autowired
	ProductService prodServ;
	
	@PostMapping("/addProduct")
	public ResponseEntity<?> addProduct(@RequestBody @Valid Product product) {
		return new ResponseEntity<Product>(prodServ.addProduct(product), HttpStatus.OK);
	}
}
