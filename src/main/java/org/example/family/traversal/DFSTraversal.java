package org.example.family.traversal;

import org.example.family.Person;

import java.util.ArrayList;
import java.util.List;

public class DFSTraversal implements TraversalStrategy {
    @Override
    public List<Person> traverse(Person root, int generations) {
        List<Person> result = new ArrayList<>();
        dfs(root, 0, generations, result);
        return result;
    }

    private void dfs(Person p, int depth, int maxDepth, List<Person> out) {
        if (depth > maxDepth) return;
        out.add(p);
        if (depth == maxDepth) return;
        for (Person c : p.getChildren()) {
            dfs(c, depth + 1, maxDepth, out);
        }
    }
}
