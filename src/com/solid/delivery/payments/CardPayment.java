package com.solid.delivery.payments;

import com.solid.delivery.interfaces.PaymentMethod;
import com.solid.delivery.models.Order;

public class CardPayment implements PaymentMethod {
    private String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(Order order, double amount) {
        // Simulação simples de pagamento
        System.out.println("Processando pagamento por cartão: " + cardNumber + " valor=" + amount);
        order.setPaid(true);
        return true;
    }

    @Override
    public String getName() {
        return "Cartão";
    }
}
