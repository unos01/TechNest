package com.technest.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.technest.models.Product;
import com.technest.models.ProductReview;

import java.util.List;

public interface ProductReviewRepository extends JpaRepository<ProductReview, Long> {
    List<ProductReview> findByProduct(Product product);
}
