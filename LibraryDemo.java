package com.mycompany.mavenproject2;import java.util.ArrayList;

abstract class LibraryItem {
    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }
    public String getItemId() {
        return itemId;
    }
    public String getTitle() {
        return title;
    }
    public int getDaysOverdue() {
        return daysOverdue;
    }
    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative.");
        }
        this.daysOverdue = daysOverdue;
    }
    public abstract double calculateLateFee();
}
class Book extends LibraryItem {
    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }
    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * 5.0;
    }
    @Override
    public String toString() {
        return String.format("Book (%d days): PHP %.2f", getDaysOverdue(), calculateLateFee());
    }
}
class Magazine extends LibraryItem {
    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }
    @Override
    public double calculateLateFee() {
        return Math.min(getDaysOverdue() * 3.0, 30.0);
    }
    @Override
    public String toString() {
        return String.format("Magazine (%d days): PHP %.2f", getDaysOverdue(), calculateLateFee());
    }
}
class DVD extends LibraryItem {
    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }
    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * 10.0;
    }
    @Override
    public String toString() {
        return String.format("DVD (%d days): PHP %.2f", getDaysOverdue(), calculateLateFee());
    }
}
public class LibraryDemo {
    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();
        items.add(new Book("B01", "Java Programming", 4));
        items.add(new Magazine("M01", "Tech Monthly", 12));
        items.add(new DVD("D01", "Algorithm Documentary", 0));

        double totalFees = 0;
        int overdueItemCount = 0;

        for (int i = 0; i < items.size(); i++) {
            LibraryItem item = items.get(i);
            double fee = item.calculateLateFee();
            totalFees += fee;
            if (fee > 0) {
                overdueItemCount++;
            }
            System.out.print(item);
            if (i < items.size() - 1) {
                System.out.print(" | ");
            }
        }
        System.out.printf("%nTotal: PHP %.2f across %d items%n", totalFees, overdueItemCount);
    }
}
