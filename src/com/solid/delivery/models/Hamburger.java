package com.solid.delivery.models;

public class Hamburger extends Product {
    private boolean withCheese;

    public Hamburger(String name, double price, boolean withCheese) {
        super(name, price);
        this.withCheese = withCheese;
    }

    public boolean isWithCheese() {
        return withCheese;
    }
}
