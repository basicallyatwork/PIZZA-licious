package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Order order;

    // all the menu options straight from the price sheet
    private static final String[] CRUSTS = {"thin", "regular", "thick", "cauliflower"};
    private static final String[] MEATS = {"pepperoni", "sausage", "ham", "bacon", "chicken", "meatball"};
    private static final String[] CHEESES = {"mozzarella", "parmesan", "ricotta", "goat cheese", "feta"};
    private static final String[] REGULAR_TOPPINGS = {"onions", "mushrooms", "bell peppers", "olives",
            "tomatoes", "spinach", "basil", "pineapple", "anchovies"};
    private static final String[] SAUCES = {"marinara", "alfredo", "pesto", "bbq", "buffalo", "olive oil"};
    private static final String[] SIDES = {"red pepper", "parmesan"};
    private static final String[] DRINK_SIZES = {"Small", "Medium", "Large"};
    private static final String[] DRINK_FLAVORS = {"Coke", "Sprite", "Lemonade", "Iced Tea", "Water"};

    // home screen - keeps running till they hit 0
    public void display() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Welcome to PIZZA-licious ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            int choice = promptInt("Choose an option: ", 0, 1);

            if (choice == 1) {
                order = new Order();   // fresh order every time
                orderScreen();
            } else {
                running = false;
                System.out.println("Goodbye!");
            }
        }
    }

    // order screen - shows what they got so far then the menu
    private void orderScreen() {
        boolean ordering = true;
        while (ordering) {
            System.out.println("\n=== Your Order ===");
            if (order.isEmpty()) {
                System.out.println("(nothing yet)");
            } else {
                // newest stuff shows at the bottom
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
                    // nothing to pick for knots so just add it
                    order.addItem(new GarlicKnots());
                    System.out.println("Garlic knots added!");
                    break;
                case 4:
                    // only leave if they confirmed or cancelled
                    if (checkout()) {
                        ordering = false;
                    }
                    break;
                case 0:
                    // throw the order away and go back home
                    order = null;
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;
            }
        }
    }

    // walks them through building the pizza
    private void addPizza() {
        System.out.println("\n--- Build Your Pizza ---");

        System.out.println("Select your crust:");
        int crustChoice = chooseFromList(CRUSTS, false);
        String crust = CRUSTS[crustChoice - 1];   // -1 cause arrays start at 0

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

        // same method for every topping type
        addToppings(pizza, "Meat", MEATS);
        addToppings(pizza, "Cheese", CHEESES);
        addToppings(pizza, "Other toppings", REGULAR_TOPPINGS);
        addToppings(pizza, "Sauce", SAUCES);
        addToppings(pizza, "Sides", SIDES);

        pizza.setStuffedCrust(promptYesNo("Would you like the pizza with stuffed crust? (y/n): "));

        order.addItem(pizza);
        System.out.println("\nAdded: " + pizza.getDescription());
    }

    // they keep picking toppings till they hit 0
    private void addToppings(Pizza pizza, String category, String[] options) {
        boolean picking = true;
        while (picking) {
            System.out.println("\n" + category + " (0 when done):");
            int choice = chooseFromList(options, true);

            if (choice == 0) {
                picking = false;
            } else {
                String name = options[choice - 1];

                // makes the right kind of topping so the price comes out right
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

    // pick a size and flavor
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

    // shows the full order and total, then confirm or cancel
    // true = done with this order, false = go back and keep ordering
    private boolean checkout() {
        // cant check out with nothing in the order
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
            // saves the receipt file
            ReceiptWriter receiptWriter = new ReceiptWriter();
            receiptWriter.saveReceipt(order);
            System.out.println("Thank you for your order!");
        } else {
            System.out.println("Order cancelled.");
        }
        order = null;
        return true;
    }

    // ---------- helpers ----------

    // prints the list with numbers and gives back what they picked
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

    // keeps asking till they type a real number in the range
    // so the app doesnt crash if they type letters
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
                // not a number, just ask again
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }

    // only takes y/yes or n/no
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