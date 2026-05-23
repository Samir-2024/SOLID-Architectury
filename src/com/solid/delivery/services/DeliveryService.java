package com.solid.delivery.services;

import com.solid.delivery.interfaces.DeliveryManager;
import com.solid.delivery.models.Order;

public class DeliveryService implements DeliveryManager {
    @Override
    public void scheduleDelivery(Order order, String address) {
        System.out.println("Entrega agendada para pedido " + order.getId() + " no endereço: " + address);
    }
}
