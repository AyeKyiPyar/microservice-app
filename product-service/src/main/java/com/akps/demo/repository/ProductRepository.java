package com.akps.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akps.demo.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{

}
