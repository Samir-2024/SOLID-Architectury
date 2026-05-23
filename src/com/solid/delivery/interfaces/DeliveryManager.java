package com.solid.delivery.interfaces;

import com.solid.delivery.models.Order;

public interface DeliveryManager {
    void scheduleDelivery(Order order, String address);
}
