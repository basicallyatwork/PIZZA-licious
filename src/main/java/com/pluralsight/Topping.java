package com.pluralsight;

// every topping has a name and can be extra
public abstract class Topping {
    private String name;
    private boolean extra;

    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    // Meat, Cheese, etc each have to write this themselves
    public abstract double getPrice(int size);

    // shows "pepperoni (extra)" if they asked for extra
    @Override
    public String toString() {
        if (extra) {
            return name + " (extra)";
        }
        return name;
    }
}