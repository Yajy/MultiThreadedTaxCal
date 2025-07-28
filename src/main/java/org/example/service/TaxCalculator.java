package org.example.service;

import org.example.model.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class TaxCalculator {
    private static final Logger logger = LoggerFactory.getLogger(TaxCalculator.class);

    public static double calculateTax(Item item) {
        double price = item.getPrice();
        String type = item.getType();

        switch (type) {
            case "raw":
                return 0.125 * price;
            case "manufactured":
                double taxOnRaw = 0.125 * price;
                return taxOnRaw + 0.02 * (price + taxOnRaw);
            case "imported":
                double importDuty = 0.10 * price;
                double costAfterDuty = price + importDuty;
                double surcharge;
                if (costAfterDuty <= 100) surcharge = 5;
                else if (costAfterDuty <= 200) surcharge = 10;
                else surcharge = 0.05 * costAfterDuty;
                return importDuty + surcharge;
            default:
                logger.warn("Invalid item type: {}", type);
                throw new IllegalArgumentException("Invalid item type: " + type);
        }
    }

    public static double calculateFinalPrice(Item item) {
        return item.getPrice() + calculateTax(item);
    }
}
