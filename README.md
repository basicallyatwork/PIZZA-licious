# 🍕 PIZZA-licious

Hey! This is my Capstone 2 project for Year Up United. It's a point of sale (POS) app for a pizza shop called PIZZA-licious. Right now the shop takes orders on paper, so I built a Java app that runs in the terminal and lets a customer build their order step by step.

## What it does

- **Home screen:** start a new order or exit
- **Order screen:** add pizzas, drinks and garlic knots. It shows what's in your order so far (newest at the bottom) and a running total
- **Build your own pizza:**
  - 3 sizes: 8", 12", 16"
  - 4 crusts: thin, regular, thick, cauliflower
  - Meats and cheeses (premium, they cost extra and you can get extra of them)
  - Regular toppings, sauces and sides (all included)
  - Stuffed crust option
- **Drinks:** small, medium or large and pick a flavor
- **Garlic knots:** $1.50
- **Checkout:** shows every item with all the toppings and the total, then you confirm or cancel
- **Receipts:** when you confirm, it saves a receipt in the `receipts` folder named by date and time (like `20261204-043512.txt`)
- If you type something wrong (like letters instead of a number), it just asks again instead of crashing
- You can't check out an empty order. If you don't get a pizza you have to get a drink or garlic knots

## How to run it

1. Clone the repo
   ```
   git clone https://github.com/basicallyatwork/PIZZA-licious.git
   ```
2. Open it in IntelliJ
3. Go to `src/main/java/com/pluralsight/Main.java` and hit run
4. Receipts show up in the `receipts` folder

## How I built it

I tried to use OOP the whole way through:

- **`OrderItem` (interface):** anything you can order has a `getPrice()` and `getDescription()`. Pizza, Drink and GarlicKnots all implement it, so one order list can hold all of them
- **`Topping` (abstract class):** every topping has a name and can be extra. Meat, Cheese, RegularTopping and Sauce extend it, and each one figures out its own price based on the pizza size
- **`Order`:** holds everything the customer adds and calculates the total
- **`ReceiptWriter`:** saves the receipt file
- **`UserInterface`:** all the screens and menus

## Class Diagram

```mermaid
classDiagram
    class OrderItem {
        <<interface>>
        +getPrice() double
        +getDescription() String
    }
    class Topping {
        <<abstract>>
        -String name
        -boolean extra
        +getPrice(int size) double
    }
    class Pizza {
        -int size
        -String crust
        -boolean stuffedCrust
        -ArrayList~Topping~ toppings
        +addTopping(Topping)
        +getPrice() double
    }
    class Drink {
        -String size
        -String flavor
    }
    class GarlicKnots
    class Meat
    class Cheese
    class RegularTopping
    class Sauce
    class Order {
        -ArrayList~OrderItem~ items
        +addItem(OrderItem)
        +isValid() boolean
        +getTotal() double
        +getOrderDetails() String
    }
    class ReceiptWriter {
        +saveReceipt(Order)
    }
    class UserInterface {
        +display()
    }

    OrderItem <|.. Pizza
    OrderItem <|.. Drink
    OrderItem <|.. GarlicKnots
    Topping <|-- Meat
    Topping <|-- Cheese
    Topping <|-- RegularTopping
    Topping <|-- Sauce
    Pizza o-- Topping
    Order o-- OrderItem
    UserInterface --> Order
    UserInterface --> ReceiptWriter
```

## Code I'm proud of

This is my favorite part. The pizza doesn't need to know if a topping is meat, cheese or a sauce. It just asks each topping for its price:

```java
for (Topping topping : toppings) {
    total += topping.getPrice(size);
}
```

Meat and cheese charge more for bigger pizzas (and more if it's extra), while regular toppings and sauces return 0. That's polymorphism. If the shop adds a new kind of topping later, I just make a new class and the pizza price still works.


## What I'd add next

- Signature pizzas like Margherita and Veggie that you can customize
- Making it available online like the shop wants