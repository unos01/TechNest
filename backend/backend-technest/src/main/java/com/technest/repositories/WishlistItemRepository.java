package com.technest.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.technest.models.User;
import com.technest.models.WishlistItem;

import java.util.List;

public interface WishlistItemRepository extends JpaRepository<WishlistItem, Long> {
    List<WishlistItem> findByUser(User user);
}
