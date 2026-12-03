# Taco-about-it

Allows customers to create a new order and customize there order selections while adding meats, cheese, sides
while also being able to add drinks and chips and salsa to the order. The customer can also see their total and receipt.

## Features

- Create a Order
- Add Taco
- Add Chips And Salsa
- Add Drink
- Validate Check out order
- Confirm or Cancel Order
- Save receipt

## How to run it

1. Clone the repository and open it in IntelliJ
2. Run `[App].java`
3. type 1 on home screen to start new order

## Screenshots

![taco-about-it-diagram.png](images/taco-about-it-diagram.png)


## Interesting code

``Add taco`` was my piece of code I was proud of, it as the toughest to start due to all the requirement like shell, size and meats and topping.

```java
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
            boolean extra = promptForString("Add extra meat (y/n): ").equalsIgnoreCase("y");
            taco.addMeat(meat, extra);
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
            boolean extra = promptForString("Add extra cheese (y/n): ").equalsIgnoreCase("y");
            taco.addCheese(cheese, extra);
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
            boolean extra = promptForString("Add extra topping (y/n): ").equalsIgnoreCase("y");
            taco.addTopping(topping, extra);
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
            boolean extra = promptForString("Add extra sauce (y/n): ").equalsIgnoreCase("y");
            taco.addSauce(sauce, extra);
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
```

## Author

[Destiny Sandoval], Year Up Java Academy