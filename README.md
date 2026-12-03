🥪 Simba Sandwich Shop

A Java command-line point-of-sale (POS) application for DELI-cious, a custom sandwich shop. Customers can build fully customized sandwiches, order signature sandwiches, add drinks and chips, review their order, and get a receipt saved to a file.

Built as Capstone 2 for the Pluralsight Java program, with a focus on Object-Oriented Design.

✨ Features
Build your own sandwich: choose bread, size (4", 8", 12"), meats, cheeses, toppings, sauces, sides, and toasting
Extra toppings: add extra of any topping (extra meat and cheese are charged by size)
Signature sandwiches (bonus): order a BLT or Philly Cheese Steak, then customize it by adding or removing toppings
Drinks and chips: choose drink size and flavor, and chip type
Live order summary: the current order and running total are shown on the order screen (newest item last)
Checkout: review the full order and total, then confirm or cancel
Receipts: each confirmed order is saved as its own file, named by date and time (yyyyMMdd-HHmmss.txt)
Input validation: invalid input is rejected with a friendly message instead of crashing the app
▶️ How to Run

Requirements: Java 17 or later, IntelliJ IDEA (or any Java IDE)

Clone the repository:
bash
git clone https://github.com/LoganSimba/simba-sandwich-shop.git
Open the project in IntelliJ.
Run the main method in com.pluralsight.RunApplication.
Follow the on-screen menus. Receipts are saved to src/main/resources/receipts/.
🖥️ Screens
Screen	Options
Home	1) New Order · 0) Exit
Order	1) Add Sandwich · 2) Add Drink · 3) Add Chips · 4) Checkout · 0) Cancel Order
Add Sandwich	Build your own, or pick a signature sandwich and customize it
Checkout	Shows order details and total · 1) Confirm · 0) Cancel
Screenshots
<!-- Replace these with your own screenshots -->

Home Screen Build a Sandwich Checkout Receipt File

🧱 Class Diagram

UML Class Diagram

Package structure
com.pluralsight          RunApplication (entry point)
com.pluralsight.models   Order, OrderItem, Sandwich, Drink, Chips,
                         Topping, PremiumTopping, Meat, Cheese,
                         RegularTopping, Sauce, Side,
                         SignatureSandwich, BLT, PhillyCheeseSteak
com.pluralsight.ui       UserInterface, AddSandwichScreen, Menu
com.pluralsight.util     ReceiptWriter, InputHelper
🧠 OOP Highlights
Interface: Sandwich, Drink, and Chips all implement OrderItem, so an Order holds them in one list and totals them without knowing each item's type.
Inheritance: Topping → PremiumTopping → Meat / Cheese, and Sandwich → SignatureSandwich → BLT / PhillyCheeseSteak.
Polymorphism: each topping calculates its own price through getBasePrice().
Encapsulation: fields are private, and prices are set once through constructors.
💡 Interesting Code: Topping Pricing

Every premium topping price in the menu scales with sandwich size: 4" = 1×, 8" = 2×, 12" = 3×. So each topping only stores its 4-inch price, and the sandwich multiplies by its size:

java
// Sandwich
public int getMultiplier() {
    return size / 4;   // 4→1, 8→2, 12→3
}

public double getPrice() {
    double total = getBreadPrice();
    for (Topping topping : toppings) {
        total += topping.getBasePrice() * getMultiplier();
    }
    return total;
}

Regular toppings, sauces, and sides return 0. Meats and cheeses add their extra charge when extra is true. One loop prices every topping correctly, with no size-by-size if statements for each topping.
