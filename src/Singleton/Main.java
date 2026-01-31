package Singleton;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        University uni = University.getInstance(
                "Tbilisi State University",
                true,
                Arrays.asList("Computer Science", "Law", "Medicine")
        );

        Student student = new Student(
                "Mari",
                "Khubashvili",
                010101010101,
                20,
                uni
        );
        System.out.println(student);

    }
}
