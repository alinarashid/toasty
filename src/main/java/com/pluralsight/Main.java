package com.pluralsight;

import com.pluralsight.screens.HomeScreen;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);   // the ONE scanner
        HomeScreen home = new HomeScreen(scanner);
        home.display();
        scanner.close();
    }
}