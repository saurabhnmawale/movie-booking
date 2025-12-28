package com.saurabh;

public class TaxService {
    public static double calculateServiceTax(int subtotal) {
        return subtotal * 0.14;
    }

    public static double calculateSwachhBharatCess(int subtotal) {
        return subtotal * 0.005;
    }

    public static double calculateKrishiKalyanCess(int subtotal) {
        return subtotal * 0.005;
    }
}

