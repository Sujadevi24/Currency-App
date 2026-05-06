package com.demo;

public class CurrencyConverter {

    // Example fixed rates
    private static final double USD_RATE = 83.0;   // 1 USD = 83 INR
    private static final double EURO_RATE = 90.0;  // 1 EURO = 90 INR

    // INR ↔ USD
    public double inrToUsd(double inr) {
        return inr / USD_RATE;
    }

    public double usdToInr(double usd) {
        return usd * USD_RATE;
    }

    // INR ↔ EURO
    public double inrToEuro(double inr) {
        return inr / EURO_RATE;
    }

    public double euroToInr(double euro) {
        return euro * EURO_RATE;
    }

    // Extra: USD ↔ EURO (optional but useful)
    public double usdToEuro(double usd) {
        double inr = usdToInr(usd);
        return inrToEuro(inr);
    }

    public double euroToUsd(double euro) {
        double inr = euroToInr(euro);
        return inrToUsd(inr);
    }
}