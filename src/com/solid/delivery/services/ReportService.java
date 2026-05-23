package com.solid.delivery.services;

import com.solid.delivery.interfaces.ReportGenerator;
import com.solid.delivery.models.Order;

public class ReportService implements ReportGenerator {
    @Override
    public String generateReport(Order order) {
        StringBuilder sb = new StringBuilder();
        sb.append("Relatório do pedido: ").append(order.getId()).append("\n");
        sb.append("Itens:\n");
        order.getItems().forEach(p -> sb.append(" - ").append(p.getName()).append(" : R$").append(p.getPrice()).append("\n"));
        sb.append("Total: R$").append(order.total()).append("\n");
        sb.append("Pago: ").append(order.isPaid()).append("\n");
        return sb.toString();
    }
}
