package org.example.family.traversal;

import org.example.family.Person;

import java.util.List;

public interface TraversalStrategy {
    /**
     * Returns persons in traversal order starting from root, up to the given generations depth (0 = self).
     */
    List<Person> traverse(Person root, int generations);
}
