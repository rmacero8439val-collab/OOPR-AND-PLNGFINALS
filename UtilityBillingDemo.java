package com.mycompany.mavenproject2;
abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public String getAccountHolder() {
        return accountHolder;
    }
    public abstract String getServiceType();
    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double kWhUsed;

    public ElectricityAccount(String accountNumber, String accountHolder, double kWhUsed) {
        super(accountNumber, accountHolder);
        if (kWhUsed < 0) {
            throw new IllegalArgumentException("Electricity usage cannot be negative.");
        }
        this.kWhUsed = kWhUsed;
    }
    @Override
    public String getServiceType() {
        return "Electricity";
    }
    @Override
    public double calculateBill() {
        if (kWhUsed <= 100) {
            return kWhUsed * 10.0;
        }
        return (100 * 10.0) + ((kWhUsed - 100) * 15.0);
    }
    @Override
    public String toString() {
        return String.format("Electricity (%.0f kWh): PHP %,.2f", kWhUsed, calculateBill());
    }
}

class WaterAccount extends UtilityAccount {
    private double cubicMetersUsed;

    public WaterAccount(String accountNumber, String accountHolder, double cubicMetersUsed) {
        super(accountNumber, accountHolder);
        if (cubicMetersUsed < 0) {
            throw new IllegalArgumentException("Water usage cannot be negative.");
        }
        this.cubicMetersUsed = cubicMetersUsed;
    }
    @Override
    public String getServiceType() {
        return "Water";
    }
    @Override
    public double calculateBill() {
        if (cubicMetersUsed <= 10) {
            return cubicMetersUsed * 20.0;
        }
        return (10 * 20.0) + ((cubicMetersUsed - 10) * 35.0);
    }
    @Override
    public String toString() {
        return String.format("Water (%.0f m³): PHP %,.2f", cubicMetersUsed, calculateBill());
    }
}
class InternetAccount extends UtilityAccount {
    private double gbUsed;

    public InternetAccount(String accountNumber, String accountHolder, double gbUsed) {
        super(accountNumber, accountHolder);
        if (gbUsed < 0) {
            throw new IllegalArgumentException("Internet usage cannot be negative.");
        }
        this.gbUsed = gbUsed;
    }
    @Override
    public String getServiceType() {
        return "Internet";
    }
    @Override
    public double calculateBill() {
        if (gbUsed <= 100) {
            return 999.0;
        }
        return 999.0 + ((gbUsed - 100) * 10.0);
    }
    @Override
    public String toString() {
        return String.format("Internet (%.0f GB): PHP %,.2f", gbUsed, calculateBill());
    }
}
public class UtilityBillingDemo {
    public static void main(String[] args) {
        UtilityAccount[] accounts = {
            new ElectricityAccount("U-101", "Science Building", 120),
            new WaterAccount("U-102", "Science Building", 15),
            new InternetAccount("U-103", "Science Building", 120)
        };
        UtilityAccount highestAccount = accounts[0];
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i].calculateBill() > highestAccount.calculateBill()) {
                highestAccount = accounts[i];
            }
            System.out.print(accounts[i]);
            if (i == 0) {
                System.out.print(" | ");
            } else if (i == 1) {
                System.out.println();
            } else {
                System.out.print(" | ");
            }
        }
        System.out.printf("Highest bill: %s, PHP %,.2f%n",
                highestAccount.getServiceType(), highestAccount.calculateBill());
    }
}
