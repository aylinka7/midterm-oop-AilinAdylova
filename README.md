Midterm Practical — Family Tree OOP Project

Overview
This is a simple, in-memory Family Tree application that models people and relationships and provides CLI commands to query ancestors, descendants, siblings, and more.

Key Features
- In-memory storage only (no DB) using Java collections.
- Encapsulated model with validation of invariants.
- Relationship rules enforced: ≤2 parents, no cycles, one active spouse.
- Queries: ancestors, descendants, siblings, children, spouse.
- CLI commands to add people/relationships and to print results.

How to Build and Run
- Requirements: Java 17+, Maven 3.8+
- Build: mvn clean package
- Run: java -jar target/MidtermOOP-1.0-SNAPSHOT.jar
- Provide commands via stdin (you can type interactively or redirect a file).

Example Session
ADD_PERSON "Aizada Toktobekova" FEMALE 1975
-> P001

ADD_PERSON "Nurlan Shaidullaev" MALE 1983
-> P002

ADD_PERSON "Aman Shaidullaev" MALE 2010
-> P003

MARRY P001 P002 2009
OK

ADD_PARENT_CHILD P001 P003
OK
ADD_PARENT_CHILD P002 P003
OK

ANCESTORS P003 2
- output rendered as an indented tree (root, then parents, then grandparents)

SIBLINGS P003
<none>

SHOW P001
P001 | Aizada Toktobekova | FEMALE | b.1975 | spouse=P002 | children=1

Commands
- ADD_PERSON "<Full Name>" <Gender> <BirthYear> [DeathYear]
- ADD_PARENT_CHILD <parentId> <childId>
- MARRY <personAId> <personBId> <Year>
- ANCESTORS <personId> <generations>
- DESCENDANTS <personId> <generations>
- SIBLINGS <personId>
- SHOW <personId>

Design Overview
OOP
- Encapsulation: All fields private, validated setters. See org.example.family.Person and subclasses.
- Inheritance/Polymorphism: Person is abstract with Adult and Minor subclasses, used at runtime via factory; Renderer has multiple implementations used at runtime.
- Abstraction/Interfaces: Renderer and TraversalStrategy are interfaces; FamilyTree exposes a clean API.

Design Patterns
- Composite (required): Person acts as a composite node with links to children and parents, enabling uniform tree operations starting from any person.
- Strategy: TraversalStrategy (DFS/BFS) defines different traversal orders; Renderer (IndentedTreeRenderer, LineRenderer) selected at runtime.
- Simple Factory: PersonFactory centralizes object creation and ID assignment using IdGenerator.

Files to Review
- org.example.family.Person (abstract) with Adult and Minor.
- org.example.family.FamilyTree (registry and business rules).
- org.example.family.traversal (Strategy for traversal order: DFS/BFS).
- org.example.family.renderer (Strategy for output formatting: indented tree vs one-line).
- org.example.family.cli.Cli (console application entry point).

UML Diagram
See docs/uml.puml (PlantUML). It shows classes, key attributes/methods, relationships, and marks where Composite/Strategy/Factory are applied.

Notes
- Error handling: invalid operations throw IllegalArgumentException; CLI catches and prints clear error messages.
- Deterministic: no randomness; Ids are P001, P002, ...
- Performance: Basic collections, should be fine up to ~100 people.
