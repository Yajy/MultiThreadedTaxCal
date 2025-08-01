package org.example;

import org.example.model.Item;
import org.junit.jupiter.api.Test;
import org.example.service.TaxCalculator;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class TaxCalculatorTest {

    @Test
    void testRawItemTax() {
        Item rawItem = new Item("Steel", 100, 1, "raw");
        double tax = TaxCalculator.calculateTax(rawItem);
        assertEquals(12.5, tax, 0.01);
    }

    @Test
    void testManufacturedItemTax() {
        Item item = new Item("Gadget", 200, 1, "manufactured");
        double tax = TaxCalculator.calculateTax(item);
        // tax: 12.5% + 2% on (price + 12.5%)
        double expected = (0.125 * 200) + 0.02 * (200 + 0.125 * 200);
        assertEquals(expected, tax, 0.01);
    }

    @Test
    void testImportedItemTaxBelow100() {
        Item item = new Item("Small Import", 50, 1, "imported");
        double importDuty = 0.10 * 50;
        double costAfterDuty = 50 + importDuty;
        double surcharge = 5;
        double expected = importDuty + surcharge;
        double tax = TaxCalculator.calculateTax(item);
        assertEquals(expected, tax, 0.01);
    }

    @Test
    void testImportedItemTaxBetween100And200() {
        Item item = new Item("Medium Import", 120, 1, "imported");
        double importDuty = 0.10 * 120;
        double costAfterDuty = 120 + importDuty;
        double surcharge = 10;
        double expected = importDuty + surcharge;
        double tax = TaxCalculator.calculateTax(item);
        assertEquals(expected, tax, 0.01);
    }

    @Test
    void testImportedItemTaxAbove200() {
        Item item = new Item("Large Import", 300, 1, "imported");
        double importDuty = 0.10 * 300;
        double costAfterDuty = 300 + importDuty;
        double surcharge = 0.05 * costAfterDuty;
        double expected = importDuty + surcharge;
        double tax = TaxCalculator.calculateTax(item);
        assertEquals(expected, tax, 0.01);
    }
}
