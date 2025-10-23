package org.example.family;

public class Minor extends Person {
    public Minor(String id, String fullName, Gender gender, int birthYear, Integer deathYear) {
        super(id, fullName, gender, birthYear, deathYear);
    }

    @Override
    public String getRole() {
        return "Minor";
    }
}
