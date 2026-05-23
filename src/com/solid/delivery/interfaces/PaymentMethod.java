package com.solid.delivery.interfaces;

import com.solid.delivery.models.Order;

public interface PaymentMethod {
    boolean pay(Order order, double amount);
    String getName();
}
