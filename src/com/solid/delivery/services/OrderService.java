package com.solid.delivery.services;

import com.solid.delivery.interfaces.OrderRepository;
import com.solid.delivery.models.Order;
import com.solid.delivery.models.Product;
import java.util.List;

public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order createOrder(List<Product> items) {
        Order order = new Order();
        items.forEach(order::addItem);
        return order;
    }

    public void saveOrder(Order order) {
        repository.save(order);
    }

    public String displayOrder(Order order) {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido: ").append(order.getId()).append("\n");
        order.getItems().forEach(p -> sb.append(p.getName()).append(" - R$").append(p.getPrice()).append("\n"));
        sb.append("Total: R$").append(order.total()).append("\n");
        sb.append("Pago: ").append(order.isPaid()).append("\n");
        return sb.toString();
    }
}
