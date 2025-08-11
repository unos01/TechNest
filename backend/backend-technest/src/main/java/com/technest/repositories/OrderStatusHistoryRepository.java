package com.technest.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.technest.models.OrderStatusHistory;

public interface OrderStatusHistoryRepository extends JpaRepository<OrderStatusHistory, Long> {
}
