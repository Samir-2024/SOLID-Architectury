package com.solid.delivery.repository;

import com.solid.delivery.interfaces.OrderRepository;
import com.solid.delivery.models.Order;
import java.util.HashMap;
import java.util.Map;

public class InMemoryOrderRepository implements OrderRepository {
    private Map<String, Order> store = new HashMap<>();

    @Override
    public void save(Order order) {
        store.put(order.getId(), order);
        System.out.println("Pedido salvo: " + order.getId());
    }

    @Override
    public Order findById(String id) {
        return store.get(id);
    }
}
