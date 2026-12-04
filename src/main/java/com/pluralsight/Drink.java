package com.pluralsight;

public class Drink implements OrderItem {
    private String size;    // Small, Medium or Large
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

    // price only depends on the size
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

    // like "Medium Coke drink - $2.50"
    @Override
    public String getDescription() {
        return String.format("%s %s drink - $%.2f", size, flavor, getPrice());
    }
}