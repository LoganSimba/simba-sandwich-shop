# Simba Sandwich Shop

A Java command-line point-of-sale (POS) application for **DELI-cious**, a custom sandwich shop.
Customers can build custom sandwiches, order signature sandwiches, add drinks and chips,
review their order, and get a receipt saved to a file.

Built as Capstone 2 for the Pluralsight Java program, with a focus on Object-Oriented Design.

## Features

- **Build your own sandwich:** choose bread, size (4", 8", 12"), meats, cheeses, toppings, sauces, sides, and toasting
- **Extra toppings:** add extra of any topping (extra meat and cheese cost more by size)
- **Signature sandwiches (bonus):** order a BLT or Philly Cheese Steak, then add or remove toppings
- **Drinks and chips:** choose drink size and flavor, and chip type
- **Order summary:** the current order and running total are shown on the order screen
- **Checkout:** review the full order and total, then confirm or cancel
- **Receipts:** each confirmed order is saved as its own file named by date and time (`yyyyMMdd-HHmmss.txt`)
- **Input validation:** invalid input shows a message instead of crashing the app

## How to Run

**Requirements:** Java 17+ and IntelliJ IDEA

1. Clone the repository:
   ```
   git clone https://github.com/LoganSimba/simba-sandwich-shop.git
   ```
2. Open the project in IntelliJ.
3. Run the `main` method in `com.pluralsight.RunApplication`.
4. Follow the menus. Receipts are saved in `src/main/resources/receipts/`.

## Screens

| Screen | Options |
|---|---|
| Home | 1) New Order, 0) Exit |
| Order | 1) Add Sandwich, 2) Add Drink, 3) Add Chips, 4) Checkout, 0) Cancel Order |
| Add Sandwich | Build your own, or pick a signature sandwich and customize it |
| Checkout | Shows order details and total, 1) Confirm, 0) Cancel |

## Screenshots

![Home Screen](images/home-screen.png)
![Build a Sandwich](images/build-sandwich.png)
![Checkout](images/checkout.png)
![Receipt](images/receipt.png)

## Class Diagram

![UML Class Diagram](images/deli-class-diagram.png)

## Project Structure

```
com.pluralsight          RunApplication (starts the app)
com.pluralsight.models   Order, OrderItem, Sandwich, Drink, Chips,
                         Topping, PremiumTopping, Meat, Cheese,
                         RegularTopping, Sauce, Side,
                         SignatureSandwich, BLT, PhillyCheeseSteak
com.pluralsight.ui       UserInterface, AddSandwichScreen, Menu
com.pluralsight.util     ReceiptWriter, InputHelper
```

## OOP Highlights

- **Interface:** `Sandwich`, `Drink`, and `Chips` implement `OrderItem`, so `Order` keeps them in one list and totals them the same way.
- **Inheritance:** `Topping` → `PremiumTopping` → `Meat` / `Cheese`, and `Sandwich` → `SignatureSandwich` → `BLT` / `PhillyCheeseSteak`.
- **Polymorphism:** each topping calculates its own price with `getBasePrice()`.
- **Encapsulation:** fields are private, and prices are set once through constructors.

## Interesting Code: Topping Pricing

Premium topping prices scale with sandwich size: 4" = 1x, 8" = 2x, 12" = 3x.
Each topping stores only its 4-inch price, and the sandwich multiplies by its size:

```java
public int getMultiplier() {
    return size / 4;   // 4 -> 1, 8 -> 2, 12 -> 3
}

public double getPrice() {
    double total = getBreadPrice();
    for (Topping topping : toppings) {
        total += topping.getBasePrice() * getMultiplier();
    }
    return total;
}
```

Regular toppings, sauces, and sides return 0. Meats and cheeses add their extra charge when `extra` is true.

## Author

Logan Simba – [GitHub](https://github.com/LoganSimba)
