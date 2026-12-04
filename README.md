# 🍞 Toasty

> **code it, load it, toast it**

Toasty is a self-order sandwich kiosk that runs in the terminal. Customers build a custom sandwich or pick a signature one, add drinks and chips, and check out with a printed receipt, all from the command line.

Built in **Java 17** with **IntelliJ** and **Maven** as Capstone 2 for the Year Up United Software pathway.

---

## ✨ Features

**Ordering**
- **Build your own sandwich**: bread, size (4", 8", 12"), meats, cheeses, veggies, sauces, sides, and toasted or not
- **Extra meat or cheese** on any sandwich
- **Signature sandwiches**: BLT and Philly Cheese Steak, which you can customize (add or remove toppings)
- **Drinks** (small, medium, large) and **chips**
- **Order summary** with a live running total
- **Checkout** with the customer's name, estimated wait time, and a receipt saved to a file

**The fun part**
- 🖼️ **Pixel-art sandwich** drawn in the terminal that updates as you add toppings
- 🔥 **Toasting animation**: the bread turns golden step by step
- 🧾 **Thermal-style receipt** with a "How did we do? ★★★★★" footer
- 🎨 **Card-style menus** with colors and a step tracker while you build
- 🔊 **Sound effects**: a welcome chime, a sizzle for meat, a pop for other toppings, a ding when the toast is done, and a bell when the order is confirmed
- 👋 **Time-of-day greeting**, random tips, friendly error messages, and a goodbye screen

---

## ▶️ How to run

**In IntelliJ:** open the project and run `Main.java` (`com.pluralsight.Main`).

**In the Mac Terminal** (best for the full experience, since IntelliJ's console can't clear the screen or redraw the animation):

```bash
# 1. Click Run in IntelliJ once so the code is compiled into target/classes
# 2. Then, from the project folder:
cd toasty
java -cp target/classes com.pluralsight.Main
```

> Run it from the project root, so receipts save to `src/main/resources/receipts/`.

---

## 🛒 How an order works

```
Home  →  New order  →  Add sandwich / drink / chips  →  Checkout  →  Receipt
                          │
                          ├─ Build your own: bread → size → meat → cheese → veggies → sauce → side → toast
                          └─ Signature: BLT or Philly → add / remove toppings → done
```

### Prices

| Item | 4" | 8" | 12" |
|---|---|---|---|
| Bread | $5.50 | $7.00 | $8.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra meat | +$0.50 | +$1.00 | +$1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra cheese | +$0.30 | +$0.60 | +$0.90 |
| Veggies, sauces, sides | free | free | free |

Drinks: small $2.00, medium $2.50, large $3.00 · Chips: $1.50

### Sample receipt

```
         ▀█▀ █▀█ ▄▀█ █▀ ▀█▀ █▄█
          █  █▄█ █▀█ ▄█  █   █
       code it, load it, toast it
- - - - - - - - - - - - - - - - - - - -
Order for   Sam
Order #     20261202-184857
Date        12/02/2026   06:48 PM
- - - - - - - - - - - - - - - - - - - -
Custom                             11.50
  8" White, toasted
  + Steak (extra)
  + Cheddar
  + Lettuce

Large Coke                          3.00
Chips - Plain                       1.50
- - - - - - - - - - - - - - - - - - - -
ITEMS                                  3
TOTAL                             $16.00
- - - - - - - - - - - - - - - - - - - -
     Sam, we'll call you when it's
                toasty!
        Ready in about 6 minutes
- - - - - - - - - - - - - - - - - - - -
       How did we do?  ★ ★ ★ ★ ★
      Thanks for toasting with us!
- - - - - - - - - - - - - - - - - - - -
```

---

## 🗂️ Project structure

```
src/main/java/com/pluralsight/
├── Main.java            starts the app
├── screens/             what the customer sees
│   ├── HomeScreen       welcome menu
│   ├── OrderScreen      add items, checkout, cancel
│   ├── SandwichScreen   build a custom or signature sandwich
│   ├── SidesScreen      drinks and chips
│   └── CheckoutScreen   name, confirm, receipt
├── models/              the data
│   ├── OrderItem        interface: getPrice(), getDescription()
│   ├── Order            the customer's order
│   ├── Sandwich         size, bread, toasted, toppings
│   ├── BLT, Philly      signature sandwiches (extend Sandwich)
│   ├── Topping          one topping (meat, cheese, regular, sauce, side)
│   └── Drink, Chips     simple order items
└── util/                static helpers
    ├── MenuData         menu options and prices
    ├── InputHelper      menu cards, input checks, friendly errors
    ├── Style            colors, cards, step tracker
    ├── Header           mascot, logo, greeting, goodbye
    ├── PixelArt         turns patterns into terminal pixels
    ├── SandwichArt      draws the sandwich layer by layer
    ├── ToastAnimation   the toasting animation
    ├── SoundFx          plays the sound effects (.wav files in resources/sounds)
    └── ReceiptWriter    builds and saves the receipt
```

---

## 📐 Class diagram

![Class diagram](diagrams/class-diagram-v2.png)

- **OrderItem** is an interface. `Sandwich`, `Drink`, and `Chips` all implement it, so the order can hold any of them in one list.
- **BLT** and **Philly** extend `Sandwich` and override `getName()`.
- **Order** owns many order items, and **Sandwich** owns many toppings.

---

## 💡 Interesting piece of code

**One list, three kinds of items (polymorphism).** `Order` doesn't care whether an item is a sandwich, a drink, or chips. It only needs each one to have a price:

```java
// Order.java
public double getTotal() {
    double total = 0;
    for (OrderItem item : items) {
        total += item.getPrice();   // each item knows its own price
    }
    return total;
}
```

A sandwich adds up its bread and toppings, a drink looks up its size, and chips are a flat $1.50. Adding a new kind of item later (like a cookie) only needs a new class that implements `OrderItem`, and `getTotal()` doesn't change at all.

---

## 🚀 Next steps

- Show prices next to each option in the menus
- "✔ Added" confirmations and an "are you sure?" before cancelling
- "Make it a meal" upsell (sandwich + drink + chips)
- Remove an item from the order
- A different sound for every topping (crunchy lettuce, squeezy sauce)
- Use enums for sizes and topping categories
- Load the menu from a CSV file, so the same app could run different shops

---

Made with ☕ and 🍞 by **Alina Rashid**
