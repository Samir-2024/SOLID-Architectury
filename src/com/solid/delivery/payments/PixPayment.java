package com.solid.delivery.payments;

import com.solid.delivery.interfaces.PaymentMethod;
import com.solid.delivery.models.Order;

public class PixPayment implements PaymentMethod {
    private String pixKey;

    public PixPayment(String pixKey) {
        this.pixKey = pixKey;
    }

    @Override
    public boolean pay(Order order, double amount) {
        System.out.println("Processando pagamento via PIX: " + pixKey + " valor=" + amount);
        order.setPaid(true);
        return true;
    }

    @Override
    public String getName() {
        return "PIX";
    }
}
