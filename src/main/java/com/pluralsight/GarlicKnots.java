package com.pluralsight;

public class GarlicKnots implements OrderItem {

    @Override
    public double getPrice() {
        return 1.50;
    }

    @Override
    public String getDescription() {
        return String.format("Garlic Knots - $%.2f", getPrice());
    }
}