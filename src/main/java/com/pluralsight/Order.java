package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private ArrayList<OrderItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(OrderItem item) {
        items.add(item);   // adds to the end, so the newest item shows last
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Rule: 0 pizzas is OK only if they bought a drink or garlic knots.
    // The only things you can add are pizzas, drinks and knots,
    // so the order is valid as long as it has at least one item.
    public boolean isValid() {
        return !items.isEmpty();
    }

    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    // Used for both the checkout screen and the receipt file
    public String getOrderDetails() {
        String text = "";
        int number = 1;
        for (OrderItem item : items) {
            text += number + ") " + item.getDescription() + "\n";
            number++;
        }
        text += "----------------------------------------\n";
        text += String.format("TOTAL: $%.2f%n", getTotal());
        return text;
    }
}