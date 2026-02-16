package com.sliit.productservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sliit.productservice.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
