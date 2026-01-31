package Singleton;

import java.util.List;

public class University {
    private static University instance;

    private String name;
    private Boolean isStateUni;
    private List<String> faculties;

    private University(String name, boolean isStateUni, List<String> faculties) {
        this.name = name;
        this.isStateUni = isStateUni;
        this.faculties = faculties;
    }

    public static University getInstance(String name, boolean isStateUniversity, List<String> faculties) {
        if (instance == null) {
            instance = new University(name, isStateUniversity, faculties);
        }
        return instance;
    }

    @Override
    public String toString() {
        return "University name: " + name +
                "\nState university: " + isStateUni +
                "\nFaculties: " + faculties;
    }

}
