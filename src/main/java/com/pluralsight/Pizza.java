package com.pluralsight;

import java.util.ArrayList;

// a pizza is an OrderItem so it can go in the order with drinks and knots
public class Pizza implements OrderItem {
    private int size;            // 8, 12 or 16
    private String crust;        // thin, regular, thick or cauliflower
    private boolean stuffedCrust;
    private ArrayList<Topping> toppings;

    public Pizza(int size, String crust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = false;          // no stuffed crust unless they ask
        this.toppings = new ArrayList<>();  // starts with no toppings
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public int getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    // price of just the pizza before toppings
    private double getBasePrice() {
        if (size == 8) {
            return 8.50;
        } else if (size == 12) {
            return 12.00;
        } else {
            return 16.50;
        }
    }

    // my favorite part - the pizza doesnt care what kind of topping it is
    // it just asks each one for its price and they figure it out themselves
    @Override
    public double getPrice() {
        double total = getBasePrice();
        for (Topping topping : toppings) {
            total += topping.getPrice(size);
        }
        return total;
    }

    // what shows on the order screen and the receipt
    @Override
    public String getDescription() {
        String text = size + "\" " + crust + " crust pizza";   // \" puts the inch mark in
        if (stuffedCrust) {
            text += " (stuffed crust)";
        }
        text += String.format(" - $%.2f", getPrice());

        if (toppings.isEmpty()) {
            text += "\n      no toppings";
        }

        // each topping on its own line, only show a price if it costs something
        for (Topping topping : toppings) {
            double price = topping.getPrice(size);
            if (price > 0) {
                text += String.format("\n      + %s ($%.2f)", topping, price);
            } else {
                text += "\n      + " + topping;
            }
        }
        return text;
    }
}