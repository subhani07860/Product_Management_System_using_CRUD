package com.solix.demo.ProductRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.solix.demo.Product.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
