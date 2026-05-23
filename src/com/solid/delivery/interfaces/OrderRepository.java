package com.solid.delivery.interfaces;

import com.solid.delivery.models.Order;

public interface OrderRepository {
    void save(Order order);
    Order findById(String id);
}
