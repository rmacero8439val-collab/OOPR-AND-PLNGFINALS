package com.mycompany.mavenproject2;
abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public abstract double calculateFee();
}
class StandardDelivery extends Delivery {
    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber);
        this.baseFee = baseFee;
    }
    @Override
    public double calculateFee() {
        return baseFee;
    }
    @Override
    public String toString() {
        return String.format("%s | Standard | PHP %.2f", getTrackingNumber(), calculateFee());
    }
}
class ExpressDelivery extends Delivery {
    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
        super(trackingNumber);
        this.baseFee = baseFee;
        this.expressSurcharge = expressSurcharge;
    }
    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }
    @Override
    public String toString() {
        return String.format("%s | Express | PHP %.2f (PHP %.0f base fee plus PHP %.0f surcharge)",
                getTrackingNumber(), calculateFee(), baseFee, expressSurcharge);
    }
}
public class DeliveryDemo {
    public static void main(String[] args) {
        Delivery d1 = new StandardDelivery("D101", 80);
        Delivery d2 = new ExpressDelivery("D102", 80, 50);

        System.out.println(d1);
        System.out.println(d2);
    }
}

