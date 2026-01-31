package FactoryPattern;

public class PartTime extends Employee{
    private int DaysWorked;
    private  double DailySalary;


    public PartTime(String name, String lastName, int personalNumber, int age,
                    int workedDays, double dailySalary) {
        super(name, lastName, personalNumber, age);
        this.DaysWorked = workedDays;
        this.DailySalary = dailySalary;
    }

    @Override
    public double getSalary() {
        return DailySalary * DaysWorked;
    }
}
