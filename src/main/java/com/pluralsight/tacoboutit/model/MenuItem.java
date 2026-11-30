package com.pluralsight.tacoboutit.model;

import java.math.BigDecimal;

public interface MenuItem {
    BigDecimal getPrice();
    String getReceiptLine();
}
