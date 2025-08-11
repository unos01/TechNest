package com.technest.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.technest.models.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
