# Taco-about-it

Allows customers to create a new order and customize their order selections while adding meats, cheese, sides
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
2. Run App
3. type 1 on home screen to start new order

## Screenshots

![taco-about-it-diagram.png](images/taco-about-it-diagram.png)

![receipt-order.png](images/receipt-order.png)


## Interesting code

``Add taco`` was my piece of code I was proud of, it was the toughest to start due to all the requirement like shell, size and meats and topping.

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
}
```

## Author

Destiny Sandoval, Year Up Java Academy