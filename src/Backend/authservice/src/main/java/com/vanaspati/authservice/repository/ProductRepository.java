package com.vanaspati.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vanaspati.authservice.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
