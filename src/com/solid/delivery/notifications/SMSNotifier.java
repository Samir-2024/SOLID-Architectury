package com.solid.delivery.notifications;

import com.solid.delivery.interfaces.Notifier;

public class SMSNotifier implements Notifier {
    @Override
    public void send(String to, String message) {
        System.out.println("[SMS] Para: " + to + " Mensagem: " + message);
    }
}
