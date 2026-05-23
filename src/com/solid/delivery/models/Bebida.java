package com.solid.delivery.models;

public class Bebida extends Product {
    private double volumeLiters;

    public Bebida(String name, double price, double volumeLiters) {
        super(name, price);
        this.volumeLiters = volumeLiters;
    }

    public double getVolumeLiters() {
        return volumeLiters;
    }
}
