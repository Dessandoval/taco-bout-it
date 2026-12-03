package com.pluralsight.tacoboutit.model;

import java.math.BigDecimal;

public class Chip implements MenuItem {
    public static final String[] SALSAS = {"salsa verde", "salsa roja", "chipotle", "habanero", "extra hot"};
    private static final BigDecimal PRICE = new BigDecimal("1.50");

    private final String salsaType;

    public Chip(String salsaType) {
        this.salsaType = salsaType;
    }

    public String getSalsaType() {
        return salsaType;
    }

    @Override
    public BigDecimal getPrice() {
        return PRICE;
    }

    @Override
    public String getReceipt() {
        return "Chips & Salsa (" + salsaType + ") - $" + getPrice();
    }
}
