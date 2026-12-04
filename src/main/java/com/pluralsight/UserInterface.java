package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Order order;

    // ================= HOME SCREEN =================
    public void display() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Welcome to PIZZA-licious ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            int choice = promptInt("Choose an option: ", 0, 1);

            if (choice == 1) {
                order = new Order();
                orderScreen();
            } else {
                running = false;
                System.out.println("Goodbye!");
            }
        }
    }

    // ================= ORDER SCREEN =================
    private void orderScreen() {
        boolean ordering = true;
        while (ordering) {
            System.out.println("\n=== Your Order ===");
            if (order.isEmpty()) {
                System.out.println("(nothing yet)");
            } else {
                // Items print in the order they were added, newest last
                for (OrderItem item : order.getItems()) {
                    System.out.println("- " + item.getDescription());
                }
                System.out.printf("Running total: $%.2f%n", order.getTotal());
            }

            System.out.println("\n1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            int choice = promptInt("Choose an option: ", 0, 4);

            switch (choice) {
                case 1:
                    System.out.println("Add Pizza coming soon!");      // Part 9
                    break;
                case 2:
                    System.out.println("Add Drink coming soon!");      // Part 10
                    break;
                case 3:
                    System.out.println("Garlic Knots coming soon!");   // Part 10
                    break;
                case 4:
                    System.out.println("Checkout coming soon!");       // Part 11
                    break;
                case 0:
                    order = null;
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;
            }
        }
    }

    // ================= HELPER METHODS =================

    // Keeps asking until the user types a whole number between min and max
    private int promptInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // not a number, fall through and ask again
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }
}