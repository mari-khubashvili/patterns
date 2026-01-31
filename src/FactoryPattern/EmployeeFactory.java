package FactoryPattern;

public class EmployeeFactory {
    public static Employee getEmployee(boolean isFullTime) {

        if (isFullTime) {
            return new FullTime(
                    "Mari",
                    "Khubashvili",
                    1010101010,
                    20,
                    30000
            );
        } else {
            return new PartTime(
                    "Nika",
                    "Beridze",
                    101010101,
                    22,
                    15,
                    100
            );
        }
    }
}
