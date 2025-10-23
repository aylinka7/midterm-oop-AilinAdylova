package org.example.family;

import java.util.*;

/**
 * Component in Composite pattern: a Person maintains links to parents and children.
 */
public abstract class Person {
    private final String id;
    private String fullName;
    private final Gender gender;
    private final int birthYear;
    private Integer deathYear; // nullable

    private final Set<Person> parents = new LinkedHashSet<>(); // max 2
    private final Set<Person> children = new LinkedHashSet<>();

    private Person spouse; // at most one active spouse
    private Integer marriageYear; // marriage year with current spouse

    protected Person(String id, String fullName, Gender gender, int birthYear, Integer deathYear) {
        validateName(fullName);
        validateYears(birthYear, deathYear);
        this.id = Objects.requireNonNull(id, "id");
        this.fullName = fullName.trim();
        this.gender = Objects.requireNonNull(gender, "gender");
        this.birthYear = birthYear;
        this.deathYear = deathYear;
    }

    // Encapsulation: getters only where appropriate
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public Gender getGender() { return gender; }
    public int getBirthYear() { return birthYear; }
    public Integer getDeathYear() { return deathYear; }

    // Controlled setters with validation
    public void setFullName(String fullName) {
        validateName(fullName);
        this.fullName = fullName.trim();
    }

    public void setDeathYear(Integer deathYear) {
        validateYears(this.birthYear, deathYear);
        this.deathYear = deathYear;
    }

    public boolean isAlive() { return deathYear == null; }

    public int ageIn(int year) {
        if (year < birthYear) throw new IllegalArgumentException("Year before birth");
        int end = (deathYear == null || year < deathYear) ? year : deathYear;
        return end - birthYear;
    }

    // Composite-like navigation
    public Set<Person> getParents() { return Collections.unmodifiableSet(parents); }
    public Set<Person> getChildren() { return Collections.unmodifiableSet(children); }

    public Optional<Person> getSpouse() { return Optional.ofNullable(spouse); }
    public Optional<Integer> getMarriageYear() { return Optional.ofNullable(marriageYear); }

    // Internal link management (package-private for FamilyTree)
    void linkParentChild(Person parent) {
        if (this.parents.size() >= 2 && !this.parents.contains(parent)) {
            throw new IllegalArgumentException("Child already has 2 parents");
        }
        this.parents.add(parent);
        parent.children.add(this);
    }

    void unlinkParentChild(Person parent) {
        this.parents.remove(parent);
        parent.children.remove(this);
    }

    void linkSpouses(Person other, int year) {
        this.spouse = other;
        this.marriageYear = year;
        other.spouse = this;
        other.marriageYear = year;
    }

    void unlinkSpouses() {
        if (this.spouse != null) {
            Person other = this.spouse;
            this.spouse = null;
            this.marriageYear = null;
            other.spouse = null;
            other.marriageYear = null;
        }
    }

    // Polymorphic hook example
    public abstract String getRole();

    // Helpers
    private static void validateName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
    }

    private static void validateYears(int birthYear, Integer deathYear) {
        if (deathYear != null && deathYear < birthYear) {
            throw new IllegalArgumentException("Death year cannot be before birth year");
        }
    }

    @Override
    public String toString() {
        String life = "b." + birthYear + (deathYear != null ? (" - d." + deathYear) : "");
        return id + " " + fullName + " (" + life + ")";
    }
}
