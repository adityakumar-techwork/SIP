package com.aditya.SIP.model;

import java.math.BigDecimal;

public class MutualFund {
    private final String id;
    private final String name;
    private BigDecimal currentPrice;


    public MutualFund(String id, String name, BigDecimal currentPrice) {
        this.id = id;
        this.name = name;
        this.currentPrice = currentPrice;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal price) {
        this.currentPrice = price;
    }
}
