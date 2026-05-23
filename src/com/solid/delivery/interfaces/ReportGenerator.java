package com.solid.delivery.interfaces;

import com.solid.delivery.models.Order;

public interface ReportGenerator {
    String generateReport(Order order);
}
