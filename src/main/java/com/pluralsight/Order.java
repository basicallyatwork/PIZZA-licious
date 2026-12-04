package com.pluralsight;

import java.util.ArrayList;

// holds everything the customer adds
public class Order {
    // one list for pizzas, drinks and knots since theyre all OrderItems
    private ArrayList<OrderItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(OrderItem item) {
        items.add(item);   // goes to the end so newest shows last
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // rule says if no pizza they gotta get a drink or knots
    // those are the only 3 things you can add so it just cant be empty
    public boolean isValid() {
        return !items.isEmpty();
    }

    // adds up every item, each one knows its own price
    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    // builds the order text once so checkout and the receipt match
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