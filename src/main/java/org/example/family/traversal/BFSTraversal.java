package org.example.family.traversal;

import org.example.family.Person;

import java.util.*;

public class BFSTraversal implements TraversalStrategy {
    @Override
    public List<Person> traverse(Person root, int generations) {
        List<Person> result = new ArrayList<>();
        Deque<Person> queue = new ArrayDeque<>();
        Deque<Integer> depths = new ArrayDeque<>();
        queue.add(root);
        depths.add(0);
        while (!queue.isEmpty()) {
            Person p = queue.remove();
            int d = depths.remove();
            if (d > generations) continue;
            result.add(p);
            if (d == generations) continue;
            for (Person c : p.getChildren()) {
                queue.add(c);
                depths.add(d + 1);
            }
        }
        return result;
    }
}
