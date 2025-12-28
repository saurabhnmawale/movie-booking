package com.saurabh;

import junit.framework.TestCase;
import com.saurabh.TaxService;

public class TaxServiceTest extends TestCase {

    public void testTaxCalculations() {
        int subtotal = 1000;
        assertEquals(140.0, TaxService.calculateServiceTax(subtotal), 0.0001);
        assertEquals(5.0, TaxService.calculateSwachhBharatCess(subtotal), 0.0001);
        assertEquals(5.0, TaxService.calculateKrishiKalyanCess(subtotal), 0.0001);
    }
}

