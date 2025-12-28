package com.saurabh;

public enum SeatCategory {
    PLATINUM(320), GOLD(280), SILVER(240);

    private final int price;

    SeatCategory(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
