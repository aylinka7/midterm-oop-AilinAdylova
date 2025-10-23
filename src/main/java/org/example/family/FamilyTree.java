package org.example.family;

import org.example.family.traversal.TraversalStrategy;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Aggregate root / Registry for persons and relationships.
 */
public final class FamilyTree {
    private final Map<String, Person> people = new LinkedHashMap<>();

    public Person addPerson(String fullName, Gender gender, int birthYear, Integer deathYear) {
        Person p = PersonFactory.create(fullName, gender, birthYear, deathYear);
        people.put(p.getId(), p);
        return p;
    }

    public Person getPerson(String id) {
        Person p = people.get(id);
        if (p == null) throw new IllegalArgumentException("Unknown person id: " + id);
        return p;
    }

    public void addParentChild(String parentId, String childId) {
        Person parent = getPerson(parentId);
        Person child = getPerson(childId);
        if (parent == child) throw new IllegalArgumentException("Cannot set a person as their own parent");
        if (wouldCreateCycle(parent, child)) {
            throw new IllegalArgumentException("Link would create a cycle: " + parentId + " -> " + childId);
        }
        if (child.getParents().size() >= 2 && !child.getParents().contains(parent)) {
            throw new IllegalArgumentException("Child already has 2 parents");
        }
        child.linkParentChild(parent);
    }

    private boolean wouldCreateCycle(Person proposedParent, Person proposedChild) {
        // check if proposedParent is a descendant of proposedChild
        Set<Person> visited = new HashSet<>();
        Deque<Person> stack = new ArrayDeque<>();
        stack.push(proposedChild);
        while (!stack.isEmpty()) {
            Person cur = stack.pop();
            if (!visited.add(cur)) continue;
            if (cur == proposedParent) return true;
            for (Person c : cur.getChildren()) stack.push(c);
        }
        return false;
    }

    public void marry(String aId, String bId, int year) {
        Person a = getPerson(aId);
        Person b = getPerson(bId);
        if (a == b) throw new IllegalArgumentException("Cannot marry self");
        if (a.getSpouse().isPresent() || b.getSpouse().isPresent()) {
            throw new IllegalArgumentException("One of the persons is already married");
        }
        a.linkSpouses(b, year);
    }

    public Optional<Person> spouseOf(String id) { return getPerson(id).getSpouse(); }

    public List<Person> childrenOf(String id) { return List.copyOf(getPerson(id).getChildren()); }

    public List<Person> siblingsOf(String id) {
        Person p = getPerson(id);
        Set<Person> sibs = new LinkedHashSet<>();
        for (Person parent : p.getParents()) {
            for (Person c : parent.getChildren()) {
                if (c != p) sibs.add(c);
            }
        }
        return List.copyOf(sibs);
    }

    public List<Person> ancestorsOf(String id, int generations) {
        if (generations < 0) throw new IllegalArgumentException("generations must be >= 0");
        Person start = getPerson(id);
        List<Person> result = new ArrayList<>();
        result.add(start);
        Set<Person> level = Set.of(start);
        for (int g = 1; g <= generations; g++) {
            Set<Person> next = new LinkedHashSet<>();
            for (Person p : level) next.addAll(p.getParents());
            result.addAll(next);
            level = next;
        }
        return result;
    }

    public List<Person> descendantsOf(String id, int generations) {
        if (generations < 0) throw new IllegalArgumentException("generations must be >= 0");
        Person start = getPerson(id);
        List<Person> result = new ArrayList<>();
        result.add(start);
        Set<Person> level = Set.of(start);
        for (int g = 1; g <= generations; g++) {
            Set<Person> next = new LinkedHashSet<>();
            for (Person p : level) next.addAll(p.getChildren());
            result.addAll(next);
            level = next;
        }
        return result;
    }

    // Utility to print a tree with a provided traversal strategy
    public List<String> renderSubtree(String id, int generations, TraversalStrategy traversal, Function<Person, String> formatter) {
        Person root = getPerson(id);
        return traversal.traverse(root, generations).stream().map(formatter).collect(Collectors.toList());
    }

    public Collection<Person> allPeople() { return Collections.unmodifiableCollection(people.values()); }
}
