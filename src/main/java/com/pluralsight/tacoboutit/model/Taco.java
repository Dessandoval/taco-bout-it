package com.pluralsight.tacoboutit.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Taco implements MenuItem {
    public static final String[] SIZES = {"Single Taco", "3-Taco Plate", "Burrito"};
    public static final String[] SHELLS = {"corn", "flour", "hard shell", "bowl"};
    public static final String[] MEATS = {"carne asada", "al pastor", "carnitas", "pollo", "chorizo", "pescado"};
    public static final String[] CHEESES = {"queso fresco", "oaxaca", "cotija", "cheddar"};
    public static final String[] REGULAR_TOPPINGS = { "lettuce", "cilantro", "onions", "tomatoes", "jalapeños","radishes", "pico de gallo", "guacamole", "corn"};
    public static final String[] SAUCES = {"salsa verde", "salsa roja", "chipotle", "habanero", "extra hot"};
    public static final String[] SIDES = {"lime wedges", "crema"};

    private String size;
    private String shell;
    private boolean coveredInSalsaAndQueso;
    private List<String> meats = new ArrayList<>();
    private List<String> extraMeats = new ArrayList<>();
    private List<String> cheeses = new ArrayList<>();
    private List<String> extraCheeses = new ArrayList<>();
    private List<String> toppings = new ArrayList<>();
    private List<String> sauces = new ArrayList<>();
    private List<String> sides = new ArrayList<>();

    public Taco(String size, String shell) {
        this.size = size;
        this.shell = shell;
    }

    public boolean isCoveredInSalsaAndQueso() {
        return coveredInSalsaAndQueso;
    }

    public void setCoveredInSalsaAndQueso(boolean coveredInSalsaAndQueso) {
        this.coveredInSalsaAndQueso = coveredInSalsaAndQueso;
    }

    public String getSize() {
        return size;
    }

    public String getShell() {
        return shell;
    }

    public void addMeat(String meat, boolean extra) {
        meats.add(meat);
        if (extra) {
            extraMeats.add(meat);
        }
    }

    // Premium cheese + optional extra cheese
    public void addCheese(String cheese, boolean extra) {
        cheeses.add(cheese);
        if (extra) {
            extraCheeses.add(cheese);
        }
    }

    // Included regular toppings, sauces, and sides
    public void addTopping(String topping) {
        toppings.add(topping);
    }

    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    public void addSide(String side) {
        sides.add(side);
    }

    // Total cost using BigDecimal addition only (no setScale)
    @Override
    public BigDecimal getPrice() {
        BigDecimal total = getPriceBySize("3.50", "5.00", "8.50");
        for (String meat : meats) {
            total = total.add(getPriceBySize("1.00", "2.00", "3.00"));
        }
        for (String extraMeat : extraMeats) {
            total = total.add(getPriceBySize("0.50", "1.00", "1.50"));
        }
        for (String cheese : cheeses) {
            total = total.add(getPriceBySize("0.75", "1.50", "2.25"));
        }
        for (String extraCheese : extraCheeses) {
            total = total.add(getPriceBySize("0.30", "0.60", "0.90"));
        }
        return total;
    }

    private BigDecimal getPriceBySize(String singlePrice, String platePrice, String burritoPrice) {
        if ("Single Taco".equals(size)) {
            return new BigDecimal(singlePrice);
        }
        if ("3-Taco Plate".equals(size)) {
            return new BigDecimal(platePrice);
        }
        if ("Burrito".equals(size)) {
            return new BigDecimal(burritoPrice);
        }
        return BigDecimal.ZERO;
    }

    // Full taco customization details for order verification and receipt output
    @Override
    public String getReceiptLine() {
        String receipt = size + " (" + shell + ") - $" + getPrice();
        if (coveredInSalsaAndQueso) {
            receipt = receipt + "\n  Covered in salsa & queso";
        }
        if (!meats.isEmpty()) {
            receipt = receipt + "\n  Meats: " + meats;
        }
        if (!extraMeats.isEmpty()) {
            receipt = receipt + "\n  Extra Meats: " + extraMeats;
        }
        if (!cheeses.isEmpty()) {
            receipt = receipt + "\n  Cheeses: " + cheeses;
        }
        if (!extraCheeses.isEmpty()) {
            receipt = receipt + "\n  Extra Cheeses: " + extraCheeses;
        }
        if (!toppings.isEmpty()) {
            receipt = receipt + "\n  Toppings: " + toppings;
        }
        if (!sauces.isEmpty()) {
            receipt = receipt + "\n  Sauces: " + sauces;
        }
        if (!sides.isEmpty()) {
            receipt = receipt + "\n  Sides: " + sides;
        }
        return receipt;
    }
}
