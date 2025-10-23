package org.example.family.cli;

import org.example.family.*;
import org.example.family.renderer.IndentedTreeRenderer;
import org.example.family.renderer.LineRenderer;
import org.example.family.renderer.Renderer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Locale;

public final class Cli {
    private final FamilyTree tree = new FamilyTree();
    private final Renderer indented = new IndentedTreeRenderer();
    private final Renderer line = new LineRenderer();

    public static void main(String[] args) throws IOException {
        new Cli().run();
    }

    private void run() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            try {
                handle(line);
            } catch (IllegalArgumentException ex) {
                System.out.println("ERROR: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("ERROR: " + ex);
            }
        }
    }

    private void handle(String input) {
        if (input.startsWith("ADD_PERSON")) {
            doAddPerson(input.substring("ADD_PERSON".length()).trim());
            return;
        }
        String[] parts = input.split("\\s+");
        switch (parts[0]) {
            case "ADD_PARENT_CHILD" -> {
                ensureArgs(parts, 3);
                tree.addParentChild(parts[1], parts[2]);
                System.out.println("OK");
            }
            case "MARRY" -> {
                ensureArgs(parts, 4);
                int year = Integer.parseInt(parts[3]);
                tree.marry(parts[1], parts[2], year);
                System.out.println("OK");
            }
            case "ANCESTORS" -> {
                ensureArgs(parts, 3);
                int generations = Integer.parseInt(parts[2]);
                var person = tree.getPerson(parts[1]);
                List<String> lines = indented.renderAncestors(person, generations);
                lines.forEach(System.out::println);
            }
            case "DESCENDANTS" -> {
                ensureArgs(parts, 3);
                int generations = Integer.parseInt(parts[2]);
                var person = tree.getPerson(parts[1]);
                List<String> lines = indented.renderDescendants(person, generations);
                lines.forEach(System.out::println);
            }
            case "SIBLINGS" -> {
                ensureArgs(parts, 2);
                List<Person> sibs = tree.siblingsOf(parts[1]);
                if (sibs.isEmpty()) {
                    System.out.println("<none>");
                } else {
                    sibs.forEach(p -> System.out.println(line.renderOneLine(p)));
                }
            }
            case "SHOW" -> {
                ensureArgs(parts, 2);
                var person = tree.getPerson(parts[1]);
                System.out.println(line.renderOneLine(person));
            }
            default -> throw new IllegalArgumentException("Unknown command: " + parts[0]);
        }
    }

    private void doAddPerson(String tail) {
        // Expect: "Full Name" GENDER BirthYear [DeathYear]
        tail = tail.trim();
        if (!tail.startsWith("\"")) throw new IllegalArgumentException("Full name must be in quotes");
        int endQuote = tail.indexOf('"', 1);
        if (endQuote < 0) throw new IllegalArgumentException("Missing closing quote for full name");
        String fullName = tail.substring(1, endQuote);
        String rest = tail.substring(endQuote + 1).trim();
        String[] parts = rest.split("\\s+");
        if (parts.length < 2) throw new IllegalArgumentException("Missing gender and birthYear");
        Gender gender = Gender.valueOf(parts[0].toUpperCase(Locale.ROOT));
        int birth = Integer.parseInt(parts[1]);
        Integer death = null;
        if (parts.length >= 3) death = Integer.valueOf(parts[2]);
        Person p = tree.addPerson(fullName, gender, birth, death);
        System.out.println("-> " + p.getId());
    }

    private static void ensureArgs(String[] parts, int expected) {
        if (parts.length < expected) throw new IllegalArgumentException("Usage error: expected at least " + expected + " tokens");
    }
}
