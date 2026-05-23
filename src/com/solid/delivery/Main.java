package com.solid.delivery;

import com.solid.delivery.interfaces.*;
import com.solid.delivery.models.*;
import com.solid.delivery.notifications.*;
import com.solid.delivery.payments.*;
import com.solid.delivery.repository.InMemoryOrderRepository;
import com.solid.delivery.services.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Configurações / injeção de dependências simples
        OrderRepository repo = new InMemoryOrderRepository();
        OrderService orderService = new OrderService(repo);
        ReportGenerator reportGenerator = new ReportService();
        DeliveryManager deliveryManager = new DeliveryService();
        Notifier email = new EmailNotifier("restaurante@exemplo.com");

        // Produtos (LSP)
        Product pizza = new Pizza("Margherita", 30.0, "M");
        Product burger = new Hamburger("Cheeseburger", 20.0, true);
        Product drink = new Bebida("Refrigerante", 6.0, 0.5);

        // Criar pedido (SRP)
        Order order = orderService.createOrder(Arrays.asList(pizza, burger, drink));

        // Pagamento (OCP)
        PaymentMethod payment = new CardPayment("1234-5678-9012-3456");
        boolean paid = payment.pay(order, order.total());
        System.out.println("Pagamento efetuado: " + paid + " via " + payment.getName());

        // Salvar pedido (SRP)
        orderService.saveOrder(order);

        // Exibir pedido
        System.out.println(orderService.displayOrder(order));

        // Relatório (ISP)
        String report = reportGenerator.generateReport(order);
        System.out.println(report);

        // Agendar entrega (ISP)
        deliveryManager.scheduleDelivery(order, "Rua Exemplo, 123");

        // Notificação (DIP)
        email.send("cliente@exemplo.com", "Seu pedido " + order.getId() + " foi confirmado.");
    }
}
