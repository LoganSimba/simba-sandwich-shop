# Simba Sandwich Shop – DELI-cious POS

A Java command-line point-of-sale (POS) application for **DELI-cious**, a custom sandwich shop.
Until now, the shop took every order on paper. This app automates the ordering process:
customers build custom sandwiches or pick a signature sandwich, add drinks and chips,
review their order, and receive a receipt saved to a file.

Built as Capstone 2 for the Pluralsight Java program, with a focus on Object-Oriented Analysis and Design.

## Features

- **Build your own sandwich:** choose bread, size (4", 8", 12"), meats, cheeses, toppings, sauces, sides, and toasting
- **Extra toppings:** add extra of any topping (extra meat and cheese cost more by size)
- **Signature sandwiches (bonus):** order a BLT or Philly Cheese Steak, then customize it by adding or removing toppings or changing toasting
- **Drinks and chips:** choose drink size and flavor, and chip type
- **Order summary:** the current order and running total are shown on the order screen, newest item last
- **Checkout:** review every item, its toppings, and the total before confirming
- **Receipts:** each confirmed order is saved as its own text file, named by the date and time it was placed
- **Input validation:** letters, blank input, or out-of-range numbers show a message instead of crashing the app

## How to Run

**Requirements:** Java 17+ and IntelliJ IDEA

1. Clone the repository:
   ```
   git clone https://github.com/LoganSimba/simba-sandwich-shop.git
   ```
2. Open the project in IntelliJ.
3. Run the `main` method in `com.pluralsight.RunApplication`.
4. Follow the menus. Receipts are saved in `src/main/resources/receipts/`
   (the folder is created automatically if it doesn't exist).

## How an Order Works

1. **Home screen:** choose `1) New Order` (or `0) Exit`).
2. **Order screen:** add as many sandwiches, drinks, and chips as you like.
3. **Add Sandwich:** build your own step by step, or choose a signature sandwich and customize it.
4. **Checkout:** review the order. `Confirm` saves the receipt, and `Cancel` discards the order.
5. You return to the home screen, ready for the next customer.

| Screen | Options |
|---|---|
| Home | 1) New Order, 0) Exit |
| Order | 1) Add Sandwich, 2) Add Drink, 3) Add Chips, 4) Checkout, 0) Cancel Order |
| Add Sandwich | 1) Build your own, 2) Signature sandwich |
| Checkout | 1) Confirm, 0) Cancel |

An order can have zero sandwiches, but it can't be empty: it needs at least chips or a drink.

## Menu and Prices

| Item | 4" | 8" | 12" |
|---|---|---|---|
| Bread (white, wheat, rye, wrap) | $5.50 | $7.00 | $8.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra meat | $0.50 | $1.00 | $1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra cheese | $0.30 | $0.60 | $0.90 |
| Regular toppings, sauces, sides | Included | Included | Included |

| Other | Small | Medium | Large |
|---|---|---|---|
| Drink | $2.00 | $2.50 | $3.00 |
| Chips | $1.50 | | |

**Signature sandwiches**
- **BLT:** 8" white, bacon, cheddar, lettuce, tomato, ranch, toasted
- **Philly Cheese Steak:** 8" white, steak, American cheese, peppers, mayo, toasted

## Sample Receipt

Saved as `src/main/resources/receipts/20261203-145612.txt`:

```
========== DELI-cious ==========
Order placed: 12/03/2026 02:56 PM
--------------------------------
8" Wheat Sandwich (Toasted) - $11.50
    Toppings: Bacon (extra), Cheddar, Lettuce, Mayo
BLT: 8" White Sandwich (Toasted) - $10.25
    Toppings: Bacon, Cheddar, Lettuce, Tomatoes, Ranch
Medium Cola Drink - $2.50
BBQ Chips - $1.50
--------------------------------
TOTAL: $25.75
================================
```

## Class Diagram

A PNG export of this diagram is also saved in the `images` folder.

```mermaid
classDiagram
    direction TB

    class RunApplication {
        +main(String[] args)$
    }

    class UserInterface {
        -Order currentOrder
        -AddSandwichScreen addSandwichScreen
        -ReceiptWriter receiptWriter
        +displayHomeScreen()
        -displayOrderScreen()
        -showCurrentOrder()
        -processAddSandwich()
        -processAddDrink()
        -processAddChips()
        -processCheckout() boolean
        -chooseFromMenu(String[] options) String
    }

    class AddSandwichScreen {
        +buildSandwich() Sandwich
        +chooseSignatureSandwich() Sandwich
        -chooseBread() String
        -chooseSize() int
        -addToppings(Sandwich s, String category, String[] options)
        -createTopping(String category, String name, boolean extra) Topping
        -customize(Sandwich s)
        -addToppingsByCategory(Sandwich s)
        -removeTopping(Sandwich s)
    }

    class Menu {
        +String[] BREADS$
        +int[] SIZES$
        +String[] MEATS$
        +String[] CHEESES$
        +String[] REGULAR_TOPPINGS$
        +String[] SAUCES$
        +String[] SIDES$
        +String[] DRINK_SIZES$
        +String[] DRINK_FLAVORS$
        +String[] CHIP_TYPES$
    }

    class InputHelper {
        -Scanner scanner$
        +readInt(String prompt, int min, int max)$ int
        +readYesNo(String prompt)$ boolean
    }

    class ReceiptWriter {
        -String RECEIPTS_FOLDER$
        +saveReceipt(Order order) boolean
        -buildFileName(Order order) String
    }

    class Order {
        -LocalDateTime orderTime
        -ArrayList~OrderItem~ items
        +addItem(OrderItem item)
        +getItems() ArrayList~OrderItem~
        +isEmpty() boolean
        +isValid() boolean
        +getOrderTime() LocalDateTime
        +placeOrder()
        +getTotal() double
        +getReceiptText() String
    }

    class OrderItem {
        <<interface>>
        +getPrice() double
        +getDescription() String
    }

    class Sandwich {
        -int size
        -String bread
        -boolean toasted
        -ArrayList~Topping~ toppings
        +addTopping(Topping topping)
        +removeTopping(String name) boolean
        +getToppings() ArrayList~Topping~
        +getSize() int
        +getBread() String
        +isToasted() boolean
        +setToasted(boolean toasted)
        +getBreadPrice() double
        +getMultiplier() int
        +getPrice() double
        +getDescription() String
    }

    class SignatureSandwich {
        <<abstract>>
        -String signatureName
        +getSignatureName() String
        +getDescription() String
    }

    class BLT {
        +BLT()
    }

    class PhillyCheeseSteak {
        +PhillyCheeseSteak()
    }

    class Drink {
        -String size
        -String flavor
        +getSize() String
        +getFlavor() String
        +getPrice() double
        +getDescription() String
    }

    class Chips {
        -double PRICE$
        -String type
        +getType() String
        +getPrice() double
        +getDescription() String
    }

    class Topping {
        <<abstract>>
        -String name
        -boolean extra
        +getName() String
        +isExtra() boolean
        +setExtra(boolean extra)
        +getBasePrice()* double
        +toString() String
    }

    class PremiumTopping {
        <<abstract>>
        -double basePrice
        -double extraPrice
        +getBasePrice() double
    }

    class Meat {
        -double BASE_PRICE$
        -double EXTRA_PRICE$
        +Meat(String name, boolean extra)
    }

    class Cheese {
        -double BASE_PRICE$
        -double EXTRA_PRICE$
        +Cheese(String name, boolean extra)
    }

    class RegularTopping {
        +getBasePrice() double
    }

    class Sauce {
        +getBasePrice() double
    }

    class Side {
        +getBasePrice() double
    }

    RunApplication --> UserInterface : starts
    UserInterface --> Order : manages
    UserInterface --> AddSandwichScreen : uses
    UserInterface --> ReceiptWriter : uses
    UserInterface ..> Menu
    UserInterface ..> InputHelper
    AddSandwichScreen ..> Menu
    AddSandwichScreen ..> InputHelper
    AddSandwichScreen ..> Sandwich : creates
    ReceiptWriter ..> Order : writes

    Order o-- "0..*" OrderItem : contains
    OrderItem <|.. Sandwich
    OrderItem <|.. Drink
    OrderItem <|.. Chips

    Sandwich <|-- SignatureSandwich
    SignatureSandwich <|-- BLT
    SignatureSandwich <|-- PhillyCheeseSteak
    Sandwich *-- "0..*" Topping : has

    Topping <|-- PremiumTopping
    Topping <|-- RegularTopping
    Topping <|-- Sauce
    Topping <|-- Side
    PremiumTopping <|-- Meat
    PremiumTopping <|-- Cheese
```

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

- **models:** what things are (sandwiches, toppings, orders) and how prices are calculated
- **ui:** the menus and questions the user sees
- **util:** shared tools for saving receipts and reading input safely

## OOP Highlights

- **Interface:** `Sandwich`, `Drink`, and `Chips` implement `OrderItem`, so `Order` keeps them in one list and totals them the same way.
- **Abstract classes:** `Topping`, `PremiumTopping`, and `SignatureSandwich` can't be created directly. They define shared behavior for their subclasses.
- **Inheritance:** `Topping` → `PremiumTopping` → `Meat` / `Cheese`, and `Sandwich` → `SignatureSandwich` → `BLT` / `PhillyCheeseSteak`.
- **Polymorphism:** each topping calculates its own price with `getBasePrice()`, and each order item with `getPrice()`.
- **Encapsulation:** fields are private, prices are set once through constructors, and helper methods are private.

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
One loop prices every topping correctly, without a separate if/else for each topping and size.

## How It Was Built

- Designed the class diagram first, then built the app from the bottom up: toppings, order items, order, utilities, and screens.
- Each feature was developed on its own Git branch (for example `feature/toppings`, `feature/ui-screens`, `feature/signature-sandwiches`) and merged into `master` when it worked.
- Work was planned with user stories on a GitHub project board.

## Future Improvements

- Remove an item from the order before checkout
- More signature sandwiches
- Save menu items and prices in a file instead of in code
- Unit tests for pricing

## Author

Logan Simba – [GitHub](https://github.com/LoganSimba)
