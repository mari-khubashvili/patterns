package Singleton;

public class Student {
    private String name;
    private String Lname;
    private int personalNumb;
    private int age;
    private University uni ;

    public Student(String firstName, String lastName, int personalNumber, int age, University university) {
        this.name = firstName;
        this.Lname = lastName;
        this.personalNumb = personalNumber;
        this.age = age;
        this.uni = university;
    }

    @Override
    public String toString() {
        return "Student info:" +
                "\nFirst name: " + name +
                "\nLast name: " + Lname +
                "\nPersonal number: " + personalNumb +
                "\nAge: " + age +
                "\n\n" + uni;
    }
}
