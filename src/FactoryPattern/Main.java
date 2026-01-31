package FactoryPattern;

public class Main {
    public static void main(String[] args) {

        Employee fullTimeEmployee = EmployeeFactory.getEmployee(true);
        Employee partTimeEmployee = EmployeeFactory.getEmployee(false);

        System.out.print("FULL TIME :");
        System.out.println(fullTimeEmployee);
        System.out.println(" ");
        System.out.print("PART TIME:");
        System.out.println(partTimeEmployee);
    }
}