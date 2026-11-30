package com.pluralsight.tacoboutit.model;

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
    private List<String> sides = new ArrayList<>()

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
}
