package com.mycompany.mavenproject2;
abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }
    public String getEmployeeId() {
        return employeeId;
    }
    public String getName() {
        return name;
    }
    public abstract double calculatePay();
}
class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        this.fixedPay = fixedPay;
    }

    @Override
    public double calculatePay() {
        return fixedPay;
    }
    @Override
    public String toString() {
        return String.format("%s | %s | PHP %,.2f", getEmployeeId(), getName(), calculatePay());
    }
}
class HourlyEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String employeeId, String name, int hoursWorked, double hourlyRate) {
        super(employeeId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
    @Override
    public String toString() {
        return String.format("%s | %s | PHP %,.2f (%d hours at PHP %.0f per hour)",
                getEmployeeId(), getName(), calculatePay(), hoursWorked, hourlyRate);
    }
}
public class EmployeeDemo {
    public static void main(String[] args) {
        Employee emp1 = new SalariedEmployee("E101", "Ana", 15000);
        Employee emp2 = new HourlyEmployee("E102", "Ben", 20, 200);

        System.out.println(emp1);
        System.out.println(emp2);
    }
}
