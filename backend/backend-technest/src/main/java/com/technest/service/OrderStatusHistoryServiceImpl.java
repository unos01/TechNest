package com.technest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.technest.models.Order;
import com.technest.models.OrderStatusHistory;
import com.technest.repositories.OrderStatusHistoryRepository;

import java.util.Date;
import java.util.List;

@Service
public class OrderStatusHistoryServiceImpl implements OrderStatusHistoryService {
    @Autowired
    private OrderStatusHistoryRepository orderStatusHistoryRepository;

    @Override
    public OrderStatusHistory addStatusHistory(Order order, String status) {
        OrderStatusHistory history = OrderStatusHistory.builder()
                .order(order)
                .status(status)
                .updatedAt(new Date())
                .build();
        return orderStatusHistoryRepository.save(history);
    }

    @Override
    public List<OrderStatusHistory> getStatusHistoryByOrder(Order order) {
        return orderStatusHistoryRepository.findAll().stream()
                .filter(h -> h.getOrder().getId().equals(order.getId()))
                .toList();
    }
}
