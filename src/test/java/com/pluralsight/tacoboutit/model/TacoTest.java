package com.pluralsight.tacoboutit.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TacoTest {

    @Test
    void singleTacoBasePrice() {
        Taco taco = new Taco("Single Taco", "corn");
        assertEquals(new BigDecimal("3.50"), taco.getPrice());
    }

    @Test
    void tacoWithPremiumAndExtraToppingsUpdatesPriceAndReceipt() {
        Taco taco = new Taco("Burrito", "flour");
        taco.addMeat("carne asada", true);
        taco.addCheese("cheddar", false);
        taco.addTopping("cilantro", false);
        taco.setCoveredInSalsaAndQueso(true);

        assertEquals(new BigDecimal("15.25"), taco.getPrice());
        assertTrue(taco.getReceipt().contains("Covered in salsa & queso"));
    }
}