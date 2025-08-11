package com.technest.service;

import java.util.List;

import com.technest.models.Order;
import com.technest.models.OrderStatusHistory;

public interface OrderStatusHistoryService {
    OrderStatusHistory addStatusHistory(Order order, String status);
    List<OrderStatusHistory> getStatusHistoryByOrder(Order order);
}
