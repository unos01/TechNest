package com.technest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.technest.models.Product;
import com.technest.models.ProductReview;
import com.technest.models.User;
import com.technest.repositories.ProductRepository;
import com.technest.repositories.ProductReviewRepository;
import com.technest.repositories.UserRepository;

import java.util.List;

@Service
public class ProductReviewService {
    @Autowired
    private ProductReviewRepository reviewRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;

    public ProductReview addReview(String username, Long productId, int rating, String comment) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Product product = productRepository.findById(productId).orElseThrow();
        ProductReview review = ProductReview.builder()
                .user(user)
                .product(product)
                .rating(rating)
                .comment(comment)
                .build();
        return reviewRepository.save(review);
    }

    public List<ProductReview> getReviewsForProduct(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow();
        return reviewRepository.findByProduct(product);
    }
}
