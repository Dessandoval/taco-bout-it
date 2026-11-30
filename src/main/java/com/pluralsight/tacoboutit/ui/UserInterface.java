package com.pluralsight.tacoboutit.ui;

import com.pluralsight.tacoboutit.model.Order;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);

    public void runHomeScreen() {
        String command;
        do {
            System.out.println();
            System.out.println("=== Welcome to Taco-bout-it  ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Enter a command: ");
            command = scanner.nextLine().trim();

            switch (command) {
                case "1" -> runOrderScreen();
                case "0" -> System.out.println("Goodbye! Thanks for visiting Taco-bout-it later.");
                default -> System.out.println("That isn't a command. Try again.");
            }
        } while (!command.equals("0"));
    }

    private void runOrderScreen() {
        Order order = new Order();
        String command;

        do {
            System.out.println();
            System.out.println("=== Order Screen ===");
            System.out.print(order);
            System.out.println("1) Add Taco");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips & Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Enter a command: ");
            command = scanner.nextLine().trim();

            switch (command) {
                case "1" -> System.out.println("TODO: Add Taco");
                case "2" -> System.out.println("TODO: Add Drink");
                case "3" -> System.out.println("TODO: Add Chips & Salsa");
                case "4" -> System.out.println("TODO: Checkout");
                case "0" -> {
                    order = null;
                    System.out.println("Order canceled. Back to Home.");
                }
                default -> System.out.println("That isn't a command. Try again.");
            }
        } while (!command.equals("0"));
    }

    // ---------- Input Validation Helpers ----------

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ignored) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private String readNonEmptyText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

}
