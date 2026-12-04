package com.pluralsight;

import java.util.ArrayList;

public class Pizza implements OrderItem {
    private int size;            // 8, 12 or 16
    private String crust;        // thin, regular, thick, cauliflower
    private boolean stuffedCrust;
    private ArrayList<Topping> toppings;

    public Pizza(int size, String crust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = false;
        this.toppings = new ArrayList<>();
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

    private double getBasePrice() {
        if (size == 8) {
            return 8.50;
        } else if (size == 12) {
            return 12.00;
        } else {
            return 16.50;
        }
    }

    @Override
    public double getPrice() {
        double total = getBasePrice();
        for (Topping topping : toppings) {
            total += topping.getPrice(size);
        }
        return total;
    }

    @Override
    public String getDescription() {
        String text = size + "\" " + crust + " crust pizza";
        if (stuffedCrust) {
            text += " (stuffed crust)";
        }
        text += String.format(" - $%.2f", getPrice());

        if (toppings.isEmpty()) {
            text += "\n      no toppings";
        }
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