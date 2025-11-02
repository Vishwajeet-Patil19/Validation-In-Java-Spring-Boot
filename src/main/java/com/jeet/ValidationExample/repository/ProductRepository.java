package com.jeet.ValidationExample.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jeet.ValidationExample.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{

}
