package com.pluralsight.tacoboutit.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem> items = new ArrayList<>();

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (MenuItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }

    @Override
    public String toString() {
        if (items.isEmpty()) {
            return "Current Order: (empty)\n";
        }
        String result = "Current Order:\n";
        for (MenuItem item : items) {
            result = result + "- " + item.getReceiptLine() + "\n";
        }
        result = result + "Total: $" + getTotal() + "\n";
        return result;
    }
}