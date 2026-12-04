package com.pluralsight;

public class Drink implements OrderItem {
    private String size;    // Small, Medium, Large
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public double getPrice() {
        if (size.equalsIgnoreCase("Small")) {
            return 2.00;
        } else if (size.equalsIgnoreCase("Medium")) {
            return 2.50;
        } else {
            return 3.00;
        }
    }

    @Override
    public String getDescription() {
        return String.format("%s %s drink - $%.2f", size, flavor, getPrice());
    }
}