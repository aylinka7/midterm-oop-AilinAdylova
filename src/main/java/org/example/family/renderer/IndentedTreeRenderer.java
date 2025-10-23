package org.example.family.renderer;

import org.example.family.Person;

import java.util.ArrayList;
import java.util.List;

public class IndentedTreeRenderer implements Renderer {
    @Override
    public List<String> renderAncestors(Person person, int generations) {
        List<String> lines = new ArrayList<>();
        renderAncestorsRec(person, 0, generations, lines);
        return lines;
    }

    private void renderAncestorsRec(Person p, int depth, int maxDepth, List<String> out) {
        if (depth > maxDepth) return;
        out.add(indent(depth) + format(p));
        if (depth == maxDepth) return;
        for (Person parent : p.getParents()) {
            renderAncestorsRec(parent, depth + 1, maxDepth, out);
        }
    }

    @Override
    public List<String> renderDescendants(Person person, int generations) {
        List<String> lines = new ArrayList<>();
        renderDescendantsRec(person, 0, generations, lines);
        return lines;
    }

    private void renderDescendantsRec(Person p, int depth, int maxDepth, List<String> out) {
        if (depth > maxDepth) return;
        out.add(indent(depth) + format(p));
        if (depth == maxDepth) return;
        for (Person child : p.getChildren()) {
            renderDescendantsRec(child, depth + 1, maxDepth, out);
        }
    }

    @Override
    public String renderOneLine(Person person) {
        return format(person);
    }

    private static String indent(int n) {
        return "  ".repeat(n);
    }

    private static String format(Person p) {
        StringBuilder sb = new StringBuilder();
        sb.append(p.getId()).append(" ").append(p.getFullName())
          .append(" (b.").append(p.getBirthYear()).append(")");
        return sb.toString();
    }
}
