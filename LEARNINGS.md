# Learnings – Project 1: Employee Management System

## What I learned
- **Layered approach** – model, repository, service, ui; each layer has one job
- **Dependency injection** – Main creates the repository and validator and passes them into the service through its constructor
- **Encapsulation** – private fields with getters and setters; no setter for id so it can't change
- **Overriding toString()** – controls how an object looks when printed
- **ArrayList and Optional** – storing employees in a List; Optional instead of returning null
- **Enums** – Department as a fixed list of values; converting user text with valueOf
- **Custom exceptions** – extending RuntimeException for invalid data and not-found cases
- **Streams** – filter, sorted with Comparator, groupingBy + averagingDouble
- **Handling bad input** – try/catch so the app shows an error instead of crashing

## Challenges and how I fixed them
- Package name included `src.main.java` → packages start after `src/main/java`
- pom.xml was empty, so Maven didn't work → added Java 21 and JUnit, ran `mvn test` until BUILD SUCCESS
- Accepted an autocomplete suggestion `return toString(name)` that didn't compile → learned to read suggestions before accepting them
- Didn't understand why HashMap was needed → used ArrayList, which is simpler and enough for a small app