package com.pluralsight;

public class Meat extends Topping {

    public Meat(String name, boolean extra) {
        super(name, extra);   // Topping handles the name and extra
    }

    // price goes up with size, and extra meat costs a little more on top
    @Override
    public double getPrice(int size) {
        double price;
        double extraPrice;

        if (size == 8) {
            price = 1.00;
            extraPrice = 0.50;
        } else if (size == 12) {
            price = 2.00;
            extraPrice = 1.00;
        } else {
            price = 3.00;
            extraPrice = 1.50;
        }

        if (isExtra()) {
            return price + extraPrice;
        }
        return price;
    }
}