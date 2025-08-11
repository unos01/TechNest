package com.technest.service;

import java.util.List;
import java.util.Map;

import com.technest.models.CartItem;

public interface CartService {
    CartItem addToCart(Long productId, int quantity, String username);
    Map<String, Object> getUserCart(String username);
    void removeFromCart(Long cartItemId, String username);
    void clearCart(String username);
    
	CartItem updateCartItem(Long cartItemId, int quantity, String username);
}
