package com.pluralsight.tacoboutit.model;

import java.math.BigDecimal;

public class Drink implements MenuItem {

    private static final String[] SIZES = {"Small", "Medium", "Large"};
    private static final BigDecimal SMALL_PRICE = new BigDecimal("2.00");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("2.50");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("3.00");

    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public BigDecimal getPrice() {
        if ("Small".equalsIgnoreCase(size)) {
            return SMALL_PRICE;
        }
        if ("Medium".equalsIgnoreCase(size)) {
            return MEDIUM_PRICE;
        }
        if ("Large".equalsIgnoreCase(size)) {
            return LARGE_PRICE;
        }
        return BigDecimal.ZERO;
    }

    @Override
    public String getReceiptLine() {
        return size + " " + flavor + " - $" + getPrice();
    }
}
