package org.example.family;

import java.time.Year;

/**
 * Simple Factory: centralizes creation + ID assignment and enforces basic invariants.
 */
public final class PersonFactory {
    private PersonFactory() {}

    public static Person create(String fullName, Gender gender, int birthYear, Integer deathYear) {
        if (deathYear != null && deathYear < birthYear) {
            throw new IllegalArgumentException("Death year cannot be before birth year");
        }
        String id = IdGenerator.nextId();
        int currentYear = Year.now().getValue();
        int age = Math.max(0, (deathYear == null ? currentYear : deathYear) - birthYear);
        if (age < 18) {
            return new Minor(id, fullName, gender, birthYear, deathYear);
        } else {
            return new Adult(id, fullName, gender, birthYear, deathYear);
        }
    }
}
