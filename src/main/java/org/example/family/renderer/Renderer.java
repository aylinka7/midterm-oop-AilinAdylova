package org.example.family.renderer;

import org.example.family.Person;

import java.util.List;

public interface Renderer {
    List<String> renderAncestors(Person person, int generations);
    List<String> renderDescendants(Person person, int generations);
    String renderOneLine(Person person);
}
