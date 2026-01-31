package FactoryPattern;

public class FullTime extends Employee {

    private double fixedSalary;

    public FullTime(String name, String lastName, int personalNumber, int age, double fixedSalary) {
        super(name, lastName, personalNumber, age);
        this.fixedSalary = fixedSalary;
    }

    @Override
    public double getSalary() {
        return fixedSalary;
    }
}
