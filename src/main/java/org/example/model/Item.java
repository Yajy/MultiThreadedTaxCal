package org.example.model;

public class Item {
    private String name;
    private double price;
    private int quantity;
    private String type; // raw, manufactured, imported
    private double tax;
    private double finalPrice;

    public Item(String name, double price, int quantity, String type) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.type = type.toLowerCase();
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public String getType() { return type; }
    public double getTax() { return tax; }
    public double getFinalPrice() { return finalPrice; }

    public void setTax(double tax) { this.tax = tax; }
    public void setFinalPrice(double finalPrice) { this.finalPrice = finalPrice; }

    @Override
    public String toString() {
        return String.format("Item{name='%s', price=%.2f, quantity=%d, type='%s', tax=%.2f, finalPrice=%.2f}",
                name, price, quantity, type, tax, finalPrice);
    }
}
