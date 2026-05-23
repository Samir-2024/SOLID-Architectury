package com.solid.delivery.notifications;

import com.solid.delivery.interfaces.Notifier;

public class EmailNotifier implements Notifier {
    private String from;

    public EmailNotifier(String from) {
        this.from = from;
    }

    @Override
    public void send(String to, String message) {
        System.out.println("[Email] De: " + from + " Para: " + to + " Mensagem: " + message);
    }
}
