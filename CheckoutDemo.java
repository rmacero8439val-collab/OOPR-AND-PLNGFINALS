package com.mycompany.mavenproject2;
import java.util.ArrayList;

abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }
    public String getName() {
        return name;
    }
    public double getUnitPrice() {
        return unitPrice;
    }
    public int getQuantity() {
        return quantity;
    }
    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }
    public abstract double calculateSubtotal();
}
class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }
    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
    @Override
    public String toString() {
        return String.format("%s (%d × PHP %.0f): PHP %.2f",
                getName(), getQuantity(), getUnitPrice(), calculateSubtotal());
    }
}
class DiscountedProduct extends Product {
    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        this.discountPercent = discountPercent;
    }
    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal() * (1.0 - discountPercent / 100.0);
    }
    @Override
    public String toString() {
        return String.format("%s (%d × PHP %.0f, %.0f%% off): PHP %.2f",
                getName(), getQuantity(), getUnitPrice(), discountPercent, calculateSubtotal());
    }
}
class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }
    @Override
    public double calculateSubtotal() {
        int bundles = getQuantity() / 3;
        int remainder = getQuantity() % 3;
        int chargeableUnits = (bundles * 2) + remainder;
        return chargeableUnits * getUnitPrice();
    }
    @Override
    public String toString() {
        return String.format("%s (%d × PHP %.0f): PHP %.2f",
                getName(), getQuantity(), getUnitPrice(), calculateSubtotal());
    }
}
public class CheckoutDemo {
    public static void main(String[] args) {
        ArrayList<Product> cart = new ArrayList<>();
        cart.add(new RegularProduct("Regular", 100, 2));
        cart.add(new DiscountedProduct("Discounted", 200, 3, 10));
        cart.add(new BundleProduct("Bundle", 50, 7));

        double grandTotal = 0;
        for (int i = 0; i < cart.size(); i++) {
            Product p = cart.get(i);
            grandTotal += p.calculateSubtotal();
            System.out.print(p);
            if (i == 0) {
                System.out.print(" | ");
            } else if (i == 1) {
                System.out.println();
            } else {
                System.out.print(" | ");
            }
        }
        System.out.printf("Grand total: PHP %.2f%n", grandTotal);
    }
}