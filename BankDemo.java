package com.mycompany.mavenproject2;
abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }
    protected boolean debit(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public abstract boolean withdraw(double amount);
}
class SavingsAccount extends BankAccount {
    private static final double MAINTAINING_BALANCE = 500.0;

    public SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || (getBalance() - amount) < MAINTAINING_BALANCE) {
            return false;
        }
        return debit(amount);
    }
}
class CheckingAccount extends BankAccount {
    private static final double TRANSACTION_FEE = 20.0;

    public CheckingAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        double totalDeduction = amount + TRANSACTION_FEE;
        if (getBalance() < totalDeduction) {
            return false;
        }
        return debit(totalDeduction);
    }
}
public class BankDemo {
    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount("SA-001", 1000.0),
            new CheckingAccount("CA-001", 1000.0)
        };

        String[] labels = {"Savings", "Checking"};

        for (int i = 0; i < accounts.length; i++) {
            boolean firstOk = accounts[i].withdraw(400.0);
            double afterFirst = accounts[i].getBalance();

            boolean secondOk = accounts[i].withdraw(200.0);
            double afterSecond = accounts[i].getBalance();

            System.out.printf("%s: PHP %,.2f after the first attempt%s | PHP %,.2f after the second%s%n",
                    labels[i],
                    afterFirst, firstOk ? "" : " (rejected)",
                    afterSecond, secondOk ? "" : " (rejected)");
        }
    }
}
