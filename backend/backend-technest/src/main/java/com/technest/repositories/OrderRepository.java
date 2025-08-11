package com.technest.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.technest.models.Order;
import com.technest.models.User;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
