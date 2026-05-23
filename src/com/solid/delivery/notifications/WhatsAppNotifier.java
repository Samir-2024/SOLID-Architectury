package com.solid.delivery.notifications;

import com.solid.delivery.interfaces.Notifier;

public class WhatsAppNotifier implements Notifier {
    @Override
    public void send(String to, String message) {
        System.out.println("[WhatsApp] Para: " + to + " Mensagem: " + message);
    }
}
