package FactoryPattern;

public abstract class Employee {

    private String name;
    private String Lname;
    private int personalNumb;
    private int age;

    public Employee(String name, String lastName, int personalNumber, int age) {
        this.name = name;
        this.Lname = lastName;
        this.personalNumb = personalNumber;
        this.age = age;
    }

    public abstract double getSalary();

    @Override
    public String toString() {
        return "Name: " + name +
                "\nLast name: " + Lname +
                "\nPersonal number: " + personalNumb +
                "\nAge: " + age +
                "\nSalary: " + getSalary();
    }

}
