package com.mycompany.mavenproject2;
abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental period must be at least 1 day.");
        }
        this.plateNumber = plateNumber;
        this.rentalDays = rentalDays;
    }
    public String getPlateNumber() {
        return plateNumber;
    }
    public int getRentalDays() {
        return rentalDays;
    }
    public abstract double calculateRentalCost();
}
class Car extends RentalVehicle {
    private final double dailyRate = 1500.0;

    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }
    @Override
    public double calculateRentalCost() {
        return getRentalDays() * dailyRate;
    }
    @Override
    public String toString() {
        return String.format("Car PHP %,.2f", calculateRentalCost());
    }
}
class Motorcycle extends RentalVehicle {
    private final double dailyRate = 600.0;
    private final double discountRate = 0.10;

    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }
    @Override
    public double calculateRentalCost() {
        double total = getRentalDays() * dailyRate;
        if (getRentalDays() >= 3) {
            total -= total * discountRate;
        }
        return total;
    }
    @Override
    public String toString() {
        return String.format("Motorcycle PHP %,.2f", calculateRentalCost());
    }
}
class Van extends RentalVehicle {
    private final double dailyRate = 2000.0;
    private final double cleaningFee = 500.0;

    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }
    @Override
    public double calculateRentalCost() {
        return (getRentalDays() * dailyRate) + cleaningFee;
    }
    @Override
    public String toString() {
        return String.format("Van PHP %,.2f", calculateRentalCost());
    }
}
public class RentalDemo {
    public static void main(String[] args) {
        RentalVehicle[] fleet = {
            new Car("ABC-123", 3),
            new Motorcycle("XYZ-789", 3),
            new Van("VAN-456", 3)
        };

        double combinedTotal = 0;
        System.out.print("Three days each: ");
        for (int i = 0; i < fleet.length; i++) {
            System.out.print(fleet[i]);
            if (i < fleet.length - 1) {
                System.out.print(" | ");
            }
            combinedTotal += fleet[i].calculateRentalCost();
        }
        System.out.printf("%nCombined total: PHP %,.2f%n", combinedTotal);
    }
}
