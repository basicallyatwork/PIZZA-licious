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
        System.out.println("Order screen coming soon!");   // we build this in Part 8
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