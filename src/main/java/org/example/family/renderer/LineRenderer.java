package org.example.family.renderer;

import org.example.family.Person;

import java.util.List;

public class LineRenderer implements Renderer {
    @Override
    public List<String> renderAncestors(Person person, int generations) {
        return List.of("Not implemented for LineRenderer");
    }

    @Override
    public List<String> renderDescendants(Person person, int generations) {
        return List.of("Not implemented for LineRenderer");
    }

    @Override
    public String renderOneLine(Person person) {
        int children = person.getChildren().size();
        String spouse = person.getSpouse().map(Person::getId).orElse("none");
        return person.getId() + " | " + person.getFullName() + " | " + person.getGender() + " | b." + person.getBirthYear() +
                (person.getDeathYear() != null ? (" | d." + person.getDeathYear()) : "") +
                " | spouse=" + spouse + " | children=" + children;
    }
}
