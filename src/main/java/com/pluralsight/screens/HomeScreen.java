package com.pluralsight.screens;

// Helpers: Header (logo + goodbye), InputHelper (friendly errors), Style (colors + cards), Sounds
import com.pluralsight.util.Header;
import com.pluralsight.util.InputHelper;
import com.pluralsight.util.Style;
import com.pluralsight.util.SoundFx;

// Keyboard input
import java.util.Scanner;

// The first screen the customer sees: start a new order or exit
public class HomeScreen {

    // The shared Scanner from Main (a field, so every method here can use it)
    private Scanner scanner;

    // Saves the shared Scanner that Main passes in
    public HomeScreen(Scanner scanner) {
        // this.scanner is the field, scanner is what was passed in
        this.scanner = scanner;
    }

    // Shows the home menu over and over until the customer picks Exit
    public void display() {
        // Flips to false when the customer exits
        boolean running = true;

        // Welcome sound, once when the app opens
        SoundFx.intro();

        while (running) {
            // Show the menu, then wait for the customer to type a choice
            printMenu();
            // Read what they typed; trim() removes extra spaces
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    // New OrderScreen each time = a brand-new empty order
                    OrderScreen orderScreen = new OrderScreen(scanner);
                    // Runs until checkout or cancel, then comes back here
                    orderScreen.display();
                    break;
                case "0":
                    // Say goodbye and stop the loop, which ends the app
                    Header.printGoodbye();
                    running = false;
                    break;
                default:
                    // Anything else: show a friendly random error, then loop again
                    System.out.println(Style.color(InputHelper.oops("1 or 0 "), Style.RED));
            }
        }
    }

    // Prints the logo header (mascot, greeting, tip), then the Home card:
    // orange title bar, numbered option, grey Exit bar, and the "› Choose:" prompt
    private void printMenu() {
        Header.printWelcome();
        System.out.println();
        System.out.println(Style.cardHeader("Home"));
        System.out.println(Style.cardOption(1, "New order"));
        System.out.println(Style.cardExit(0, "Exit"));

        // print (not println) so the customer types on the same line
        System.out.print(Style.prompt());
    }
}
