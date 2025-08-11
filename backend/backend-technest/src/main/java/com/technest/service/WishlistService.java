package com.technest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.technest.models.Product;
import com.technest.models.User;
import com.technest.models.WishlistItem;
import com.technest.repositories.ProductRepository;
import com.technest.repositories.UserRepository;
import com.technest.repositories.WishlistItemRepository;

import java.util.List;

@Service
public class WishlistService {
    @Autowired
    private WishlistItemRepository wishlistItemRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;

    public List<WishlistItem> getWishlistForUser(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return wishlistItemRepository.findByUser(user);
    }

    public WishlistItem addToWishlist(String username, Long productId) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Product product = productRepository.findById(productId).orElseThrow();
        WishlistItem item = WishlistItem.builder().user(user).product(product).build();
        return wishlistItemRepository.save(item);
    }

    public void removeFromWishlist(String username, Long productId) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Product product = productRepository.findById(productId).orElseThrow();
        List<WishlistItem> items = wishlistItemRepository.findByUser(user);
        items.stream().filter(i -> i.getProduct().getId().equals(productId)).forEach(wishlistItemRepository::delete);
    }
}
