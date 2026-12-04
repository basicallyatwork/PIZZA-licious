package com.pluralsight;

public class Cheese extends Topping {

    public Cheese(String name, boolean extra) {
        super(name, extra);   // Topping handles the name and extra
    }

    // price goes up with size, and extra cheese costs a little more on top
    @Override
    public double getPrice(int size) {
        double price;
        double extraPrice;

        if (size == 8) {
            price = 0.75;
            extraPrice = 0.30;
        } else if (size == 12) {
            price = 1.50;
            extraPrice = 0.60;
        } else {
            price = 2.25;
            extraPrice = 0.90;
        }

        if (isExtra()) {
            return price + extraPrice;
        }
        return price;
    }
}