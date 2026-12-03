package com.pluralsight.screens;

// Helpers: Header (logo + goodbye), InputHelper (friendly errors), Style (colors + cards)
import com.pluralsight.util.Header;
import com.pluralsight.util.InputHelper;
import com.pluralsight.util.Style;

import java.util.Scanner;

// The first screen the customer sees: start a new order or exit
public class HomeScreen {

    // The shared Scanner from Main (a field, so every method here can use it)
    private Scanner scanner;

    // Saves the shared Scanner that Main passes in
    public HomeScreen(Scanner scanner) {
        this.scanner = scanner;   // this.scanner = the field, scanner = what was passed in
    }

    // Shows the home menu over and over until the customer picks Exit
    public void display() {
        boolean running = true;   // flips to false when the customer exits

        while (running) {
            // Show the menu, then wait for the customer to type a choice
            printMenu();
            String choice = scanner.nextLine().trim();   // trim() removes extra spaces

            switch (choice) {
                case "1":
                    // New OrderScreen each time = a brand-new empty order
                    OrderScreen orderScreen = new OrderScreen(scanner);
                    orderScreen.display();   // runs until checkout or cancel, then comes back here
                    break;
                case "0":
                    // Say goodbye and stop the loop, which ends the app
                    Header.printGoodbye();
                    running = false;
                    break;
                default:
                    // Anything else: show a friendly random error, then loop again
                    System.out.println(Style.color(InputHelper.oops("1 or 0"), Style.RED));
            }
        }
    }

    // Prints the logo header, then the home menu card
    private void printMenu() {
        // mascot, logo, greeting, tip
        Header.printWelcome();
        System.out.println();
        // orange title bar
        System.out.println(Style.cardHeader("Home"));
        // numbered option
        System.out.println(Style.cardOption(1, "New order"));
        // grey exit bar
        System.out.println(Style.cardExit(0, "Exit"));
        // "› Choose: " (print, not println, so input stays on the same line)
        System.out.print(Style.prompt());
    }
}
