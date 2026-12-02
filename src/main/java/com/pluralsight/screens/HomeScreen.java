package com.pluralsight.screens;

import com.pluralsight.util.Header;
import com.pluralsight.util.InputHelper;
import com.pluralsight.util.Style;

import java.util.Scanner;

// The first screen: start a new order or exit
public class HomeScreen {

    private Scanner scanner;

    // Uses the app's one shared Scanner
    public HomeScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    // Shows the menu until the user picks Exit
    public void display() {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    OrderScreen orderScreen = new OrderScreen(scanner);
                    orderScreen.display();
                    break;
                case "0":
                    System.out.println("Thanks for visiting! Goodbye.");
                    running = false;
                    break;
                default:
                    System.out.println(Style.color(InputHelper.oops("1 or 0"), Style.RED));
            }
        }
    }

    // Prints the home menu as a solid card
    private void printMenu() {
        Header.printWelcome();
        System.out.println();
        System.out.println(Style.cardHeader("Home"));
        System.out.println(Style.cardOption(1, "New order"));
        System.out.println(Style.cardExit(0, "Exit"));
        System.out.print(Style.prompt());
    }
}