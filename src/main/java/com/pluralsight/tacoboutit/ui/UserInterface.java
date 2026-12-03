package com.pluralsight.tacoboutit.ui;


import com.pluralsight.tacoboutit.data.ReceiptWriter;
import com.pluralsight.tacoboutit.model.*;

import java.util.List;
import java.util.Scanner;

public class UserInterface {
     static Scanner scanner = new Scanner(System.in);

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
                case "0" -> System.out.println("Goodbye! Thanks for visiting Taco-bout-it.");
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
                case "1" -> addTaco(order);
                case "2" -> addDrink(order);
                case "3" -> addChips(order);
                case "4" -> checkout(order);
                case "0" -> {
                    order = null;
                    System.out.println("Order canceled. Back to Home.");
                }
                default -> System.out.println("That isn't a command. Try again.");
            }
        } while (!command.equals("0") && !command.equals("4"));
    }

    private void addTaco(Order order) {
        int shellChoice = promptForInt("Select shell:", Taco.SHELLS);
        String shell = Taco.SHELLS[shellChoice - 1];

        int sizeChoice = promptForInt("Select taco size:", Taco.SIZES);
        String size = Taco.SIZES[sizeChoice - 1];
        Taco taco = new Taco(size, shell);
        boolean addMeat = true;
        boolean addCheese = true;
        boolean addTopping = true;
        boolean addSauce = true;


        while (addMeat) {
            String choice = promptForString("Add a meat (y/n): ");
            if (choice.equalsIgnoreCase("n")) {
                addMeat = false;
            } else if (choice.equalsIgnoreCase("y")) {
                int meatChoice = promptForInt("Select meat:", Taco.MEATS);
                String meat = Taco.MEATS[meatChoice - 1];
                boolean extra = promptForString("Add extra? (y/n): ").equalsIgnoreCase("y");
                taco.addMeat(meat, extra);
                addMeat = false;
            } else {
                System.out.println("Please enter y or n.");
            }
        }

        while (addCheese) {
            String choice = promptForString("Add a cheese (y/n): ");
            if (choice.equalsIgnoreCase("n")) {
                addCheese = false;
            } else if (choice.equalsIgnoreCase("y")) {
                int cheeseChoice = promptForInt("Select cheese:", Taco.CHEESES);
                String cheese = Taco.CHEESES[cheeseChoice - 1];
                boolean extra = promptForString("Add extra? (y/n): ").equalsIgnoreCase("y");
                taco.addCheese(cheese, extra);
                addCheese = false;
            } else {
                System.out.println("Please enter y or n.");
            }
        }

        while (addTopping) {
            String choice = promptForString("Add another topping (y/n): ");
            if (choice.equalsIgnoreCase("n")) {
                addTopping = false;
            } else if (choice.equalsIgnoreCase("y")) {
                int toppingChoice = promptForInt("Select topping:", Taco.REGULAR_TOPPINGS);
                String topping = Taco.REGULAR_TOPPINGS[toppingChoice - 1];
                boolean extra = promptForString("Add extra? (y/n): ").equalsIgnoreCase("y");
                taco.addTopping(topping, extra);
                addTopping = false;
            } else {
                System.out.println("Please enter y or n.");
            }
        }

        while (addSauce) {
            String choice = promptForString("Add a sauce (y/n): ");
            if (choice.equalsIgnoreCase("n")) {
                addSauce = false;
            } else if (choice.equalsIgnoreCase("y")) {
                int sauceChoice = promptForInt("Select sauce:", Taco.SAUCES);
                String sauce = Taco.SAUCES[sauceChoice - 1];
                boolean extra = promptForString("Add extra? (y/n): ").equalsIgnoreCase("y");
                taco.addSauce(sauce, extra);
                addSauce = false;
            } else {
                System.out.println("Please enter y or n.");
            }
        }

        boolean covered = promptForString("Would you like the taco/burrito covered in salsa and queso?  (y/n): ").equalsIgnoreCase("y");
        taco.setCoveredInSalsaAndQueso(covered);

        order.addItem(taco);
        System.out.println("Added: " + taco.getReceipt());
        pressEnterToContinue();
    }

    private void addDrink(Order order) {
        int sizeChoice = promptForInt("Select drink size:", Drink.SIZES);
        String size = Drink.SIZES[sizeChoice - 1];
        String flavor = promptForString("Enter drink flavor: ");
        Drink drink = new Drink(size, flavor);
        order.addItem(drink);
        System.out.println("Added: " + drink.getReceipt());
        pressEnterToContinue();
    }

    private void addChips(Order order) {
        String salsaType = Chip.SALSAS[promptForInt("Select salsa type:", Chip.SALSAS) - 1];
        Chip chip = new Chip(salsaType);
        order.addItem(chip);
        System.out.println("Added: " + chip.getReceipt());
        pressEnterToContinue();
    }

    private int promptForInt(String heading, String[] options) {
        while (true) {
            System.out.println(heading);
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            try {
                int value = Integer.parseInt(promptForString("Enter a number: "));
                if (value >= 1 && value <= options.length) {
                    return value;
                }
                System.out.println("That number is invalid. Try again.");
            } catch (NumberFormatException ignored) {
                System.out.println("Please enter a valid number. like 1");
            }
        }
    }

    private String promptForString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private boolean checkout(Order order) {
        List<MenuItem> items = order.getItems();
        boolean hasTaco = false;
        boolean hasSideOrDrink = false;

        for (MenuItem item : items) {
            if (item instanceof Taco) {
                hasTaco = true;
            } else if (item instanceof Chip || item instanceof Drink) {
                hasSideOrDrink = true;
            }
        }

        if (items.isEmpty() || (!hasTaco && !hasSideOrDrink)) {
            System.out.println("Your order is empty. Add a taco, chips, or a drink before checking out.");
            pressEnterToContinue();
            return false;
        }

        System.out.println("=== Order Summary ===");
        for (MenuItem item : items) {
            System.out.println(item.getReceipt());
        }

        try {
            while (true) {
                String input = promptForString("Enter confirm or cancel: ");
                if (input.equalsIgnoreCase("Confirm")) {
                    ReceiptWriter.saveReceipt(order);
                    System.out.println("Order confirmed and receipt saved.");
                    pressEnterToContinue();
                    return true;
                } else if (input.equalsIgnoreCase("Cancel")) {
                    System.out.println("Order canceled.");
                    pressEnterToContinue();
                    return false;
                } else {
                    System.out.println("Type confirm or cancel.");
                }
            }
        } catch (Exception e) {
            System.out.println("Could not complete checkout: " + e.getMessage());
            pressEnterToContinue();
            return false;
        }
    }

    public static void pressEnterToContinue() {
        System.out.println();
        System.out.print("Press Enter to go back to the menu...");
        scanner.nextLine();
    }
}
