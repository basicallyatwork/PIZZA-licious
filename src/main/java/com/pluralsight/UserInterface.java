package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Order order;

    // Menu options (from the price sheet)
    private static final String[] CRUSTS = {"thin", "regular", "thick", "cauliflower"};
    private static final String[] MEATS = {"pepperoni", "sausage", "ham", "bacon", "chicken", "meatball"};
    private static final String[] CHEESES = {"mozzarella", "parmesan", "ricotta", "goat cheese", "feta"};
    private static final String[] REGULAR_TOPPINGS = {"onions", "mushrooms", "bell peppers", "olives",
            "tomatoes", "spinach", "basil", "pineapple", "anchovies"};
    private static final String[] SAUCES = {"marinara", "alfredo", "pesto", "bbq", "buffalo", "olive oil"};
    private static final String[] SIDES = {"red pepper", "parmesan"};
    private static final String[] DRINK_SIZES = {"Small", "Medium", "Large"};
    private static final String[] DRINK_FLAVORS = {"Coke", "Sprite", "Lemonade", "Iced Tea", "Water"};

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
                    addPizza();
                    break;
                case 2:
                    addDrink();
                    break;
                case 3:
                    order.addItem(new GarlicKnots());
                    System.out.println("Garlic knots added!");
                    break;
                case 4:
                    // checkout returns true when the order is finished (confirmed or cancelled)
                    if (checkout()) {
                        ordering = false;
                    }
                    break;
                case 0:
                    order = null;
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;
            }
        }
    }

    // ================= ADD PIZZA =================
    private void addPizza() {
        System.out.println("\n--- Build Your Pizza ---");

        System.out.println("Select your crust:");
        int crustChoice = chooseFromList(CRUSTS, false);
        String crust = CRUSTS[crustChoice - 1];

        System.out.println("Pizza size:");
        System.out.println("1) Personal 8\"");
        System.out.println("2) Medium 12\"");
        System.out.println("3) Large 16\"");
        int sizeChoice = promptInt("Choose a size: ", 1, 3);
        int size;
        if (sizeChoice == 1) {
            size = 8;
        } else if (sizeChoice == 2) {
            size = 12;
        } else {
            size = 16;
        }

        Pizza pizza = new Pizza(size, crust);

        addToppings(pizza, "Meat", MEATS);
        addToppings(pizza, "Cheese", CHEESES);
        addToppings(pizza, "Other toppings", REGULAR_TOPPINGS);
        addToppings(pizza, "Sauce", SAUCES);
        addToppings(pizza, "Sides", SIDES);

        pizza.setStuffedCrust(promptYesNo("Would you like the pizza with stuffed crust? (y/n): "));

        order.addItem(pizza);
        System.out.println("\nAdded: " + pizza.getDescription());
    }

    // Lets the user keep picking toppings from one category until they choose 0
    private void addToppings(Pizza pizza, String category, String[] options) {
        boolean picking = true;
        while (picking) {
            System.out.println("\n" + category + " (0 when done):");
            int choice = chooseFromList(options, true);

            if (choice == 0) {
                picking = false;
            } else {
                String name = options[choice - 1];

                if (category.equals("Sauce")) {
                    pizza.addTopping(new Sauce(name));
                } else {
                    boolean extra = promptYesNo("Extra " + name + "? (y/n): ");
                    if (category.equals("Meat")) {
                        pizza.addTopping(new Meat(name, extra));
                    } else if (category.equals("Cheese")) {
                        pizza.addTopping(new Cheese(name, extra));
                    } else {
                        pizza.addTopping(new RegularTopping(name, extra));
                    }
                }
                System.out.println(name + " added.");
            }
        }
    }

    // ================= ADD DRINK =================
    private void addDrink() {
        System.out.println("\n--- Add a Drink ---");
        System.out.println("Size: 1) Small $2.00  2) Medium $2.50  3) Large $3.00");
        int sizeChoice = promptInt("Choose a size: ", 1, 3);

        System.out.println("Flavor:");
        int flavorChoice = chooseFromList(DRINK_FLAVORS, false);

        Drink drink = new Drink(DRINK_SIZES[sizeChoice - 1], DRINK_FLAVORS[flavorChoice - 1]);
        order.addItem(drink);
        System.out.println("Added: " + drink.getDescription());
    }

    // ================= CHECKOUT =================
    // Returns true if the order is done (confirmed or cancelled), false to keep ordering
    private boolean checkout() {
        if (!order.isValid()) {
            System.out.println("\nYour order is empty. Add a pizza, or if no pizza, a drink or garlic knots.");
            return false;
        }

        System.out.println("\n=== Checkout ===");
        System.out.print(order.getOrderDetails());
        System.out.println("\n1) Confirm");
        System.out.println("0) Cancel");
        int choice = promptInt("Choose an option: ", 0, 1);

        if (choice == 1) {
            ReceiptWriter receiptWriter = new ReceiptWriter();
            receiptWriter.saveReceipt(order);
            System.out.println("Thank you for your order!");
        } else {
            System.out.println("Order cancelled.");
        }
        order = null;
        return true;
    }

    // ================= HELPER METHODS =================

    // Prints a numbered list and returns the number the user picked
    private int chooseFromList(String[] options, boolean allowZero) {
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }
        if (allowZero) {
            System.out.println("0) Done");
            return promptInt("Choose: ", 0, options.length);
        }
        return promptInt("Choose: ", 1, options.length);
    }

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

    private boolean promptYesNo(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("y") || input.equalsIgnoreCase("yes")) {
                return true;
            }
            if (input.equalsIgnoreCase("n") || input.equalsIgnoreCase("no")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }
}