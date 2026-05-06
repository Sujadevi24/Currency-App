package com.demo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CurrencyConverterTest {

    CurrencyConverter c = new CurrencyConverter();

    @Test
    void testInrToUsd() {
        assertEquals(1.0, c.inrToUsd(83), 0.01);
    }

    @Test
    void testUsdToInr() {
        assertEquals(8300, c.usdToInr(100), 0.01);
    }

    @Test
    void testInrToEuro() {
        assertEquals(1.0, c.inrToEuro(90), 0.01);
    }

    @Test
    void testEuroToInr() {
        assertEquals(9000, c.euroToInr(100), 0.01);
    }

    @Test
    void testUsdToEuro() {
        assertEquals( (100 * 83.0) / 90.0, c.usdToEuro(100), 0.01);
    }

    @Test
    void testEuroToUsd() {
        assertEquals( (100 * 90.0) / 83.0, c.euroToUsd(100), 0.01);
    }
}