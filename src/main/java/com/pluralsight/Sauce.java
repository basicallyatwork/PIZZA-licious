package com.pluralsight;

public class Sauce extends Topping {

    public Sauce(String name) {
        super(name, false);
    }

    @Override
    public double getPrice(int size) {
        return 0;
    }
}