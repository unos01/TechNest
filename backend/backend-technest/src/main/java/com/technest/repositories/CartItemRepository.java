package com.technest.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.technest.models.CartItem;
import com.technest.models.Product;
import com.technest.models.User;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUser(User user);
    void deleteByUser(User user);
    CartItem findByUserAndProduct(User user, Product product);
    


}
