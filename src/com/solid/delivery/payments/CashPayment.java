package com.solid.delivery.payments;

import com.solid.delivery.interfaces.PaymentMethod;
import com.solid.delivery.models.Order;

public class CashPayment implements PaymentMethod {

    @Override
    public boolean pay(Order order, double amount) {
        System.out.println("Pagamento em dinheiro recebido. valor=" + amount);
        order.setPaid(true);
        return true;
    }

    @Override
    public String getName() {
        return "Dinheiro";
    }
}
