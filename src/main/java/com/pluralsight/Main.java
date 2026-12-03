package com.pluralsight;

import com.pluralsight.screens.HomeScreen;
import java.util.Scanner;

// Entry point of Toasty: sets up input and opens the home screen
public class Main {

    // Java starts the program here (static: runs before any objects exist)
    public static void main(String[] args) {
        // The only Scanner in the app; every screen gets this same one
        Scanner scanner = new Scanner(System.in);

        // Open the home screen; the whole app runs inside display()
        HomeScreen home = new HomeScreen(scanner);
        home.display();

        // Customer chose Exit, so close the Scanner
        scanner.close();
    }
}
